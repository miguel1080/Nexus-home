package br.com.gestcondominio.billing.controller;

import br.com.gestcondominio.billing.dto.SubBudgetUnitQuotaResponse;
import br.com.gestcondominio.billing.dto.UnitQuotaResponse;
import br.com.gestcondominio.billing.services.QuotaService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/unit-quotas")
public class UnitQuotaController {
    private final QuotaService quotaService;

    public UnitQuotaController(QuotaService quotaService) {
        this.quotaService = quotaService;
    }

    @PostMapping("/budgets/{budgetId}")
    public List<UnitQuotaResponse> generate(@PathVariable Long budgetId) {
        return quotaService.generateBudgetQuotas(budgetId);
    }

    @PostMapping("/sub-budgets/{subBudgetId}")
    public List<SubBudgetUnitQuotaResponse> generateSubBudget(@PathVariable Long subBudgetId) {
        return quotaService.generateSubBudgetQuotas(subBudgetId);
    }
}
