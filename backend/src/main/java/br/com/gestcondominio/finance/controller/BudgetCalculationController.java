package br.com.gestcondominio.finance.controller;

import br.com.gestcondominio.finance.services.BudgetCalculationService;
import br.com.gestcondominio.finance.dto.UnitShare;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/budget-calculations")
public class BudgetCalculationController {
    private final BudgetCalculationService budgetCalculationService;

    public BudgetCalculationController(BudgetCalculationService budgetCalculationService) {
        this.budgetCalculationService = budgetCalculationService;
    }

    @PostMapping("/{budgetId}/quotas")
    public List<UnitShare> calculate(@PathVariable Long budgetId) {
        return budgetCalculationService.calculateQuotas(budgetId);
    }
}
