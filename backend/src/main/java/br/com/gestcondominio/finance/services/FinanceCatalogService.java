package br.com.gestcondominio.finance.services;

import br.com.gestcondominio.core.exceptions.DomainException;
import br.com.gestcondominio.finance.dto.*;
import br.com.gestcondominio.finance.entities.*;
import br.com.gestcondominio.finance.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FinanceCatalogService {
    private final ExpenseCategoryRepository expenseCategoryRepository;
    private final BudgetCategoryRepository budgetCategoryRepository;
    private final SubBudgetRepository subBudgetRepository;
    private final SubBudgetCategoryRepository subBudgetCategoryRepository;
    private final BudgetObservationRepository budgetObservationRepository;
    private final BudgetUnitRepository budgetUnitRepository;
    private final BudgetCategoryUnitRepository budgetCategoryUnitRepository;
    private final SubBudgetCategoryUnitRepository subBudgetCategoryUnitRepository;
    private final FinanceService financeService;

    public FinanceCatalogService(ExpenseCategoryRepository expenseCategoryRepository, BudgetCategoryRepository budgetCategoryRepository, SubBudgetRepository subBudgetRepository, SubBudgetCategoryRepository subBudgetCategoryRepository, BudgetObservationRepository budgetObservationRepository, BudgetUnitRepository budgetUnitRepository, BudgetCategoryUnitRepository budgetCategoryUnitRepository, SubBudgetCategoryUnitRepository subBudgetCategoryUnitRepository, FinanceService financeService) {
        this.expenseCategoryRepository = expenseCategoryRepository;
        this.budgetCategoryRepository = budgetCategoryRepository;
        this.subBudgetRepository = subBudgetRepository;
        this.subBudgetCategoryRepository = subBudgetCategoryRepository;
        this.budgetObservationRepository = budgetObservationRepository;
        this.budgetUnitRepository = budgetUnitRepository;
        this.budgetCategoryUnitRepository = budgetCategoryUnitRepository;
        this.subBudgetCategoryUnitRepository = subBudgetCategoryUnitRepository;
        this.financeService = financeService;
    }

    @Transactional
    public ExpenseCategoryResponse createCategory(ExpenseCategoryRequest request) {
        ExpenseCategory entity = new ExpenseCategory();
        entity.setName(request.name());
        return toCategoryResponse(expenseCategoryRepository.save(entity));
    }

    public List<ExpenseCategoryResponse> findCategories() {
        return expenseCategoryRepository.findAll().stream().map(this::toCategoryResponse).toList();
    }

    @Transactional
    public BudgetCategoryResponse createBudgetCategory(BudgetCategoryRequest request) {
        financeService.requireBudgetEditable(request.budgetId());
        Budget budget = financeService.getBudget(request.budgetId());
        ExpenseCategory category = expenseCategoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new DomainException("Expense category not found"));
        BudgetCategory entity = new BudgetCategory();
        entity.setBudget(budget);
        entity.setCategory(category);
        entity.setAmountCents(request.amountCents());
        return toBudgetCategoryResponse(budgetCategoryRepository.save(entity));
    }

    public List<BudgetCategoryResponse> findBudgetCategories(Long budgetId) {
        return budgetCategoryRepository.findByBudgetId(budgetId).stream().map(this::toBudgetCategoryResponse).toList();
    }

    @Transactional
    public SubBudgetResponse createSubBudget(SubBudgetRequest request) {
        financeService.requireBudgetEditable(request.budgetId());
        Budget budget = financeService.getBudget(request.budgetId());
        SubBudget entity = new SubBudget();
        entity.setBudget(budget);
        entity.setName(request.name());
        entity.setBudgetDate(request.budgetDate());
        return toSubBudgetResponse(subBudgetRepository.save(entity));
    }

    public List<SubBudgetResponse> findSubBudgets(Long budgetId) {
        return subBudgetRepository.findByBudgetId(budgetId).stream().map(this::toSubBudgetResponse).toList();
    }

    public SubBudget getSubBudget(Long id) { return subBudgetRepository.findById(id).orElseThrow(() -> new DomainException("Sub budget not found")); }

    public SubBudgetResponse getSubBudgetResponse(Long id) {
        return toSubBudgetResponse(getSubBudget(id));
    }

    @Transactional
    public SubBudgetCategoryResponse createSubBudgetCategory(SubBudgetCategoryRequest request) {
        SubBudget subBudget = getSubBudget(request.subBudgetId());
        financeService.requireBudgetEditable(subBudget.getBudget().getId());
        ExpenseCategory category = expenseCategoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new DomainException("Expense category not found"));
        SubBudgetCategory entity = new SubBudgetCategory();
        entity.setSubBudget(subBudget);
        entity.setCategory(category);
        entity.setDescription(request.description());
        entity.setAmountCents(request.amountCents());
        return toSubBudgetCategoryResponse(subBudgetCategoryRepository.save(entity));
    }

    public List<SubBudgetCategoryResponse> findSubBudgetCategories(Long subBudgetId) {
        return subBudgetCategoryRepository.findBySubBudgetId(subBudgetId).stream().map(this::toSubBudgetCategoryResponse).toList();
    }

    @Transactional
    public BudgetObservationResponse createObservation(BudgetObservationRequest request) {
        financeService.requireBudgetEditable(request.budgetId());
        Budget budget = financeService.getBudget(request.budgetId());
        BudgetObservation entity = new BudgetObservation();
        entity.setBudget(budget);
        entity.setUnitCode(request.unitCode());
        entity.setDescription(request.description());
        return toObservationResponse(budgetObservationRepository.save(entity));
    }

    public List<BudgetObservationResponse> findObservations(Long budgetId) {
        return budgetObservationRepository.findByBudgetId(budgetId).stream().map(this::toObservationResponse).toList();
    }

    @Transactional
    public BudgetUnitResponse createBudgetUnit(BudgetUnitRequest request) {
        Budget budget = financeService.getBudget(request.budgetId());
        BudgetUnit entity = new BudgetUnit();
        entity.setBudget(budget);
        entity.setUnitCode(request.unitCode());
        return toBudgetUnitResponse(budgetUnitRepository.save(entity));
    }

    public List<BudgetUnitResponse> findBudgetUnits(Long budgetId) {
        return budgetUnitRepository.findByBudgetId(budgetId).stream().map(this::toBudgetUnitResponse).toList();
    }

    @Transactional
    public BudgetCategoryUnitResponse createBudgetCategoryUnit(BudgetCategoryUnitRequest request) {
        BudgetCategory budgetCategory = budgetCategoryRepository.findById(request.budgetCategoryId())
                .orElseThrow(() -> new DomainException("Budget category not found"));
        BudgetCategoryUnit entity = new BudgetCategoryUnit();
        entity.setBudgetCategory(budgetCategory);
        entity.setUnitCode(request.unitCode());
        return toBudgetCategoryUnitResponse(budgetCategoryUnitRepository.save(entity));
    }

    public List<BudgetCategoryUnitResponse> findBudgetCategoryUnits(Long budgetCategoryId) {
        return budgetCategoryUnitRepository.findByBudgetCategoryId(budgetCategoryId).stream().map(this::toBudgetCategoryUnitResponse).toList();
    }

    @Transactional
    public SubBudgetCategoryUnitResponse createSubBudgetCategoryUnit(SubBudgetCategoryUnitRequest request) {
        SubBudgetCategory subBudgetCategory = subBudgetCategoryRepository.findById(request.subBudgetCategoryId())
                .orElseThrow(() -> new DomainException("Sub budget category not found"));
        SubBudgetCategoryUnit entity = new SubBudgetCategoryUnit();
        entity.setSubBudgetCategory(subBudgetCategory);
        entity.setUnitCode(request.unitCode());
        return toSubBudgetCategoryUnitResponse(subBudgetCategoryUnitRepository.save(entity));
    }

    public List<SubBudgetCategoryUnitResponse> findSubBudgetCategoryUnits(Long subBudgetCategoryId) {
        return subBudgetCategoryUnitRepository.findBySubBudgetCategoryId(subBudgetCategoryId).stream().map(this::toSubBudgetCategoryUnitResponse).toList();
    }

    private ExpenseCategoryResponse toCategoryResponse(ExpenseCategory entity) {
        return new ExpenseCategoryResponse(entity.getId(), entity.getName());
    }

    private BudgetCategoryResponse toBudgetCategoryResponse(BudgetCategory entity) {
        return new BudgetCategoryResponse(
                entity.getId(), entity.getBudget().getId(),
                entity.getCategory().getId(), entity.getCategory().getName(),
                entity.getAmountCents());
    }

    private SubBudgetResponse toSubBudgetResponse(SubBudget entity) {
        return new SubBudgetResponse(
                entity.getId(), entity.getBudget().getId(),
                entity.getName(), entity.getBudgetDate());
    }

    private SubBudgetCategoryResponse toSubBudgetCategoryResponse(SubBudgetCategory entity) {
        return new SubBudgetCategoryResponse(
                entity.getId(), entity.getSubBudget().getId(),
                entity.getCategory().getId(), entity.getCategory().getName(),
                entity.getDescription(), entity.getAmountCents());
    }

    private BudgetObservationResponse toObservationResponse(BudgetObservation entity) {
        return new BudgetObservationResponse(
                entity.getId(), entity.getBudget().getId(),
                entity.getUnitCode(), entity.getDescription());
    }

    private BudgetUnitResponse toBudgetUnitResponse(BudgetUnit entity) {
        return new BudgetUnitResponse(
                entity.getId(), entity.getBudget().getId(),
                entity.getUnitCode());
    }

    private BudgetCategoryUnitResponse toBudgetCategoryUnitResponse(BudgetCategoryUnit entity) {
        return new BudgetCategoryUnitResponse(
                entity.getId(), entity.getBudgetCategory().getId(),
                entity.getUnitCode());
    }

    private SubBudgetCategoryUnitResponse toSubBudgetCategoryUnitResponse(SubBudgetCategoryUnit entity) {
        return new SubBudgetCategoryUnitResponse(
                entity.getId(), entity.getSubBudgetCategory().getId(),
                entity.getUnitCode());
    }
}
