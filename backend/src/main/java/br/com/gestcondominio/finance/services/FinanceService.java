package br.com.gestcondominio.finance.services;

import br.com.gestcondominio.condominium.dto.UnitResponse;
import br.com.gestcondominio.condominium.services.UnitService;
import br.com.gestcondominio.core.exceptions.DomainException;
import br.com.gestcondominio.finance.dto.BudgetResponse;
import br.com.gestcondominio.finance.dto.ExpenseRequest;
import br.com.gestcondominio.finance.dto.ExpenseResponse;
import br.com.gestcondominio.finance.dto.SubBudgetResponse;
import br.com.gestcondominio.finance.entities.Budget;
import br.com.gestcondominio.finance.entities.Expense;
import br.com.gestcondominio.finance.entities.ExpenseCategory;
import br.com.gestcondominio.finance.entities.SubBudget;
import br.com.gestcondominio.finance.enums.BudgetStatus;
import br.com.gestcondominio.finance.repository.BudgetRepository;
import br.com.gestcondominio.finance.repository.ExpenseCategoryRepository;
import br.com.gestcondominio.finance.repository.ExpenseRepository;
import br.com.gestcondominio.finance.repository.SubBudgetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class FinanceService {
    private final BudgetRepository budgetRepository;
    private final ExpenseRepository expenseRepository;
    private final ExpenseCategoryRepository expenseCategoryRepository;
    private final SubBudgetRepository subBudgetRepository;
    private final UnitService unitService;

    public FinanceService(BudgetRepository budgetRepository, ExpenseRepository expenseRepository, ExpenseCategoryRepository expenseCategoryRepository, SubBudgetRepository subBudgetRepository, UnitService unitService) {
        this.budgetRepository = budgetRepository;
        this.expenseRepository = expenseRepository;
        this.expenseCategoryRepository = expenseCategoryRepository;
        this.subBudgetRepository = subBudgetRepository;
        this.unitService = unitService;
    }

    public BudgetResponse getBudgetResponse(Long budgetId) {
        return toBudgetResponse(getBudget(budgetId));
    }

    public Budget getBudget(Long budgetId) {
        return budgetRepository.findById(budgetId).orElseThrow(() -> new DomainException("Budget not found"));
    }

    public SubBudgetResponse getSubBudgetResponse(Long subBudgetId) {
        SubBudget subBudget = subBudgetRepository.findById(subBudgetId).orElseThrow(() -> new DomainException("Sub budget not found"));
        return new SubBudgetResponse(subBudget.getId(), subBudget.getBudget().getId(), subBudget.getName(), subBudget.getBudgetDate());
    }

    public void requireBudgetEditable(Long budgetId) {
        Budget budget = getBudget(budgetId);
        if (BudgetStatus.APPROVED.equals(budget.getStatus())) {
            throw new DomainException("Approved budgets cannot be changed");
        }
    }

    @Transactional
    public ExpenseResponse createExpense(ExpenseRequest request) {
        requireBudgetEditable(request.budgetId());
        Budget budget = getBudget(request.budgetId());
        ExpenseCategory category = expenseCategoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new DomainException("Expense category not found"));
        Expense expense = new Expense();
        expense.setBudget(budget);
        expense.setCategory(category);
        expense.setDescription(request.description());
        expense.setAmountCents(request.amountCents());
        expense.setExpenseDate(request.expenseDate());
        return toExpenseResponse(expenseRepository.save(expense));
    }

    public List<ExpenseResponse> findExpensesByBudgetId(Long budgetId) {
        return expenseRepository.findByBudgetId(budgetId).stream().map(this::toExpenseResponse).toList();
    }

    public Map<String, Integer> splitExpenseByPermillage(Integer expenseCents) {
        List<UnitResponse> activeUnits = unitService.findActiveUnitResponses();
        Map<String, Integer> result = new LinkedHashMap<>();
        for (UnitResponse unit : activeUnits) {
            int unitShare = BigDecimal.valueOf(expenseCents)
                    .multiply(unit.permillage())
                    .divide(BigDecimal.valueOf(1000), 0, RoundingMode.HALF_UP)
                    .intValue();
            result.put(unit.code(), unitShare);
        }
        return result;
    }

    @Transactional
    public Budget approveBudget(Long budgetId) {
        unitService.validatePermillage();
        Budget budget = getBudget(budgetId);
        budget.setStatus(BudgetStatus.APPROVED);
        return budgetRepository.save(budget);
    }

    BudgetResponse toBudgetResponse(Budget budget) {
        return new BudgetResponse(
                budget.getId(), budget.getYear(), budget.getVersion(),
                budget.getBudgetDate(), budget.getStatus().name());
    }

    private ExpenseResponse toExpenseResponse(Expense expense) {
        return new ExpenseResponse(
                expense.getId(), expense.getBudget().getId(),
                expense.getCategory().getId(), expense.getCategory().getName(),
                expense.getDescription(), expense.getAmountCents(),
                expense.getExpenseDate());
    }
}
