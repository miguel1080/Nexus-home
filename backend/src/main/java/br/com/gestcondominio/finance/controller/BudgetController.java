package br.com.gestcondominio.finance.controller;

import br.com.gestcondominio.finance.dto.BudgetRequest;
import br.com.gestcondominio.finance.dto.BudgetResponse;
import br.com.gestcondominio.finance.services.BudgetService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/budgets")
public class BudgetController {
    private final BudgetService budgetService;
    public BudgetController(BudgetService budgetService) { this.budgetService = budgetService; }
    @GetMapping public List<BudgetResponse> findAll() { return budgetService.findAll(); }
    @PostMapping public BudgetResponse create(@Valid @RequestBody BudgetRequest request) { return budgetService.create(request); }
    @PostMapping("/{id}/approve") public BudgetResponse approve(@PathVariable Long id) { return budgetService.approve(id); }
}
