package br.com.gestcondominio.billing.services;

import br.com.gestcondominio.billing.dto.SubBudgetUnitQuotaResponse;
import br.com.gestcondominio.billing.dto.UnitQuotaResponse;
import br.com.gestcondominio.billing.entities.SubBudgetUnitQuota;
import br.com.gestcondominio.billing.entities.UnitQuota;
import br.com.gestcondominio.billing.repository.SubBudgetUnitQuotaRepository;
import br.com.gestcondominio.billing.repository.UnitQuotaRepository;
import br.com.gestcondominio.finance.dto.BudgetResponse;
import br.com.gestcondominio.finance.dto.SubBudgetResponse;
import br.com.gestcondominio.finance.dto.UnitShare;
import br.com.gestcondominio.finance.services.FinanceCatalogService;
import br.com.gestcondominio.finance.services.BudgetCalculationService;
import br.com.gestcondominio.finance.services.FinanceService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class QuotaService {
    private final UnitQuotaRepository unitQuotaRepository;
    private final SubBudgetUnitQuotaRepository subBudgetUnitQuotaRepository;
    private final FinanceService financeService;
    private final FinanceCatalogService financeCatalogService;
    private final BudgetCalculationService budgetCalculationService;

    public QuotaService(UnitQuotaRepository unitQuotaRepository, SubBudgetUnitQuotaRepository subBudgetUnitQuotaRepository, FinanceService financeService, FinanceCatalogService financeCatalogService, BudgetCalculationService budgetCalculationService) {
        this.unitQuotaRepository = unitQuotaRepository;
        this.subBudgetUnitQuotaRepository = subBudgetUnitQuotaRepository;
        this.financeService = financeService;
        this.financeCatalogService = financeCatalogService;
        this.budgetCalculationService = budgetCalculationService;
    }

    @Transactional
    public List<UnitQuotaResponse> generateBudgetQuotas(Long budgetId) {
        BudgetResponse budget = financeService.getBudgetResponse(budgetId);
        for (UnitShare share : budgetCalculationService.calculateQuotas(budgetId)) {
            UnitQuota quota = unitQuotaRepository.findByBudgetIdAndUnitCode(budgetId, share.unitCode()).orElseGet(UnitQuota::new);
            quota.setBudgetId(budget.id());
            quota.setUnitCode(share.unitCode());
            quota.setMonthlyCents(share.monthlyCents());
            quota.setAnnualCents(share.annualCents());
            unitQuotaRepository.save(quota);
        }
        return unitQuotaRepository.findByBudgetId(budgetId).stream().map(this::toUnitQuotaResponse).toList();
    }

    @Transactional
    public List<SubBudgetUnitQuotaResponse> generateSubBudgetQuotas(Long subBudgetId) {
        SubBudgetResponse subBudget = financeCatalogService.getSubBudgetResponse(subBudgetId);
        for (UnitShare share : budgetCalculationService.calculateSubBudgetQuotas(subBudgetId)) {
            SubBudgetUnitQuota quota = subBudgetUnitQuotaRepository.findBySubBudgetIdAndUnitCode(subBudgetId, share.unitCode()).orElseGet(SubBudgetUnitQuota::new);
            quota.setSubBudgetId(subBudget.id());
            quota.setUnitCode(share.unitCode());
            quota.setMonthlyCents(share.monthlyCents());
            quota.setAnnualCents(share.annualCents());
            subBudgetUnitQuotaRepository.save(quota);
        }
        return subBudgetUnitQuotaRepository.findBySubBudgetId(subBudgetId).stream().map(this::toSubBudgetQuotaResponse).toList();
    }

    private UnitQuotaResponse toUnitQuotaResponse(UnitQuota q) {
        return new UnitQuotaResponse(
                q.getId(), q.getBudgetId(), q.getUnitCode(),
                q.getMonthlyCents(), q.getAnnualCents());
    }

    private SubBudgetUnitQuotaResponse toSubBudgetQuotaResponse(SubBudgetUnitQuota q) {
        return new SubBudgetUnitQuotaResponse(
                q.getId(), q.getSubBudgetId(), q.getUnitCode(),
                q.getMonthlyCents(), q.getAnnualCents());
    }
}
