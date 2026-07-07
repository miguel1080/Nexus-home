package br.com.gestcondominio.finance.controller;

import br.com.gestcondominio.finance.dto.*;
import br.com.gestcondominio.finance.services.FinanceCatalogService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/finance/catalog")
public class FinanceCatalogController {
    private final FinanceCatalogService service;

    public FinanceCatalogController(FinanceCatalogService service) {
        this.service = service;
    }

    @PostMapping("/expense-categories")
    @ResponseStatus(HttpStatus.CREATED)
    public ExpenseCategoryResponse createCategory(@Valid @RequestBody ExpenseCategoryRequest request) {
        return service.createCategory(request);
    }

    @GetMapping("/expense-categories")
    public List<ExpenseCategoryResponse> categories() {
        return service.findCategories();
    }

    @PostMapping("/budget-categories")
    @ResponseStatus(HttpStatus.CREATED)
    public BudgetCategoryResponse createBudgetCategory(@Valid @RequestBody BudgetCategoryRequest request) {
        return service.createBudgetCategory(request);
    }

    @GetMapping("/budgets/{budgetId}/categories")
    public List<BudgetCategoryResponse> budgetCategories(@PathVariable Long budgetId) {
        return service.findBudgetCategories(budgetId);
    }

    @PostMapping("/sub-budgets")
    @ResponseStatus(HttpStatus.CREATED)
    public SubBudgetResponse createSubBudget(@Valid @RequestBody SubBudgetRequest request) {
        return service.createSubBudget(request);
    }

    @GetMapping("/budgets/{budgetId}/sub-budgets")
    public List<SubBudgetResponse> subBudgets(@PathVariable Long budgetId) {
        return service.findSubBudgets(budgetId);
    }

    @PostMapping("/sub-budget-categories")
    @ResponseStatus(HttpStatus.CREATED)
    public SubBudgetCategoryResponse createSubBudgetCategory(@Valid @RequestBody SubBudgetCategoryRequest request) {
        return service.createSubBudgetCategory(request);
    }

    @GetMapping("/sub-budgets/{subBudgetId}/categories")
    public List<SubBudgetCategoryResponse> subBudgetCategories(@PathVariable Long subBudgetId) {
        return service.findSubBudgetCategories(subBudgetId);
    }

    @PostMapping("/observations")
    @ResponseStatus(HttpStatus.CREATED)
    public BudgetObservationResponse createObservation(@Valid @RequestBody BudgetObservationRequest request) {
        return service.createObservation(request);
    }

    @GetMapping("/budgets/{budgetId}/observations")
    public List<BudgetObservationResponse> observations(@PathVariable Long budgetId) {
        return service.findObservations(budgetId);
    }

    @PostMapping("/budget-units")
    @ResponseStatus(HttpStatus.CREATED)
    public BudgetUnitResponse createBudgetUnit(@Valid @RequestBody BudgetUnitRequest request) {
        return service.createBudgetUnit(request);
    }

    @GetMapping("/budgets/{budgetId}/units")
    public List<BudgetUnitResponse> budgetUnits(@PathVariable Long budgetId) {
        return service.findBudgetUnits(budgetId);
    }

    @PostMapping("/budget-category-units")
    @ResponseStatus(HttpStatus.CREATED)
    public BudgetCategoryUnitResponse createBudgetCategoryUnit(@Valid @RequestBody BudgetCategoryUnitRequest request) {
        return service.createBudgetCategoryUnit(request);
    }

    @GetMapping("/budget-categories/{budgetCategoryId}/units")
    public List<BudgetCategoryUnitResponse> budgetCategoryUnits(@PathVariable Long budgetCategoryId) {
        return service.findBudgetCategoryUnits(budgetCategoryId);
    }

    @PostMapping("/sub-budget-category-units")
    @ResponseStatus(HttpStatus.CREATED)
    public SubBudgetCategoryUnitResponse createSubBudgetCategoryUnit(
            @Valid @RequestBody SubBudgetCategoryUnitRequest request) {
        return service.createSubBudgetCategoryUnit(request);
    }

    @GetMapping("/sub-budget-categories/{subBudgetCategoryId}/units")
    public List<SubBudgetCategoryUnitResponse> subBudgetCategoryUnits(@PathVariable Long subBudgetCategoryId) {
        return service.findSubBudgetCategoryUnits(subBudgetCategoryId);
    }
}
