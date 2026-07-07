package br.com.gestcondominio.finance.services;

import br.com.gestcondominio.finance.dto.BudgetRequest;
import br.com.gestcondominio.finance.dto.BudgetResponse;
import br.com.gestcondominio.finance.entities.Budget;
import br.com.gestcondominio.finance.repository.BudgetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BudgetService {
    private final BudgetRepository budgetRepository;
    private final FinanceService financeService;
    public BudgetService(BudgetRepository budgetRepository, FinanceService financeService) { this.budgetRepository = budgetRepository; this.financeService = financeService; }

    public BudgetResponse create(BudgetRequest request) {
        Budget budget = new Budget();
        budget.setYear(request.year());
        budget.setVersion(request.version());
        budget.setBudgetDate(request.budgetDate());
        return financeService.toBudgetResponse(budgetRepository.save(budget));
    }

    public List<BudgetResponse> findAll() {
        return budgetRepository.findAll().stream().map(financeService::toBudgetResponse).toList();
    }

    public BudgetResponse approve(Long budgetId) {
        return financeService.toBudgetResponse(financeService.approveBudget(budgetId));
    }
}
