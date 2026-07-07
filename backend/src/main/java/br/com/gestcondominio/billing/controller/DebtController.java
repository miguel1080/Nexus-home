package br.com.gestcondominio.billing.controller;

import br.com.gestcondominio.billing.dto.DebtSummaryResponse;
import br.com.gestcondominio.billing.services.DebtService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/debts")
public class DebtController {
    private final DebtService debtService;

    public DebtController(DebtService debtService) {
        this.debtService = debtService;
    }

    @GetMapping("/unit")
    public DebtSummaryResponse summarizeUnit(@RequestParam String unitCode, @RequestParam Long budgetId) {
        return debtService.summarizeUnitBudget(unitCode, budgetId);
    }
}
