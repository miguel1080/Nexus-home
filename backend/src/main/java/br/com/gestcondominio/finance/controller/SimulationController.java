package br.com.gestcondominio.finance.controller;

import br.com.gestcondominio.finance.dto.UnitShare;
import br.com.gestcondominio.finance.services.BudgetCalculationService;
import br.com.gestcondominio.finance.services.FinanceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/simulations")
public class SimulationController {

    private final FinanceService financeService;
    private final BudgetCalculationService budgetCalculationService;

    public SimulationController(FinanceService financeService, BudgetCalculationService budgetCalculationService) {
        this.financeService = financeService;
        this.budgetCalculationService = budgetCalculationService;
    }

    @GetMapping("/expenses/split")
    public Map<String, Integer> splitExpense(@RequestParam Integer amountCents) {
        return financeService.splitExpenseByPermillage(amountCents);
    }

    @GetMapping("/budgets/{id}/quotas")
    public List<UnitShare> previewQuotas(@PathVariable Long id) {
        return budgetCalculationService.calculateQuotas(id);
    }
}