package br.com.gestcondominio.finance.services;

import br.com.gestcondominio.condominium.dto.UnitResponse;
import br.com.gestcondominio.condominium.services.UnitService;
import br.com.gestcondominio.finance.entities.BudgetCategoryUnit;
import br.com.gestcondominio.finance.entities.BudgetCategory;
import br.com.gestcondominio.finance.entities.SubBudgetCategory;
import br.com.gestcondominio.finance.entities.SubBudgetCategoryUnit;
import br.com.gestcondominio.finance.dto.UnitShare;
import br.com.gestcondominio.finance.repository.BudgetCategoryUnitRepository;
import br.com.gestcondominio.finance.repository.BudgetCategoryRepository;
import br.com.gestcondominio.finance.repository.SubBudgetCategoryRepository;
import br.com.gestcondominio.finance.repository.SubBudgetCategoryUnitRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class BudgetCalculationService {
    private final BudgetCategoryRepository budgetCategoryRepository;
    private final BudgetCategoryUnitRepository budgetCategoryUnitRepository;
    private final SubBudgetCategoryRepository subBudgetCategoryRepository;
    private final SubBudgetCategoryUnitRepository subBudgetCategoryUnitRepository;
    private final UnitService unitService;

    public BudgetCalculationService(BudgetCategoryRepository budgetCategoryRepository, BudgetCategoryUnitRepository budgetCategoryUnitRepository, SubBudgetCategoryRepository subBudgetCategoryRepository, SubBudgetCategoryUnitRepository subBudgetCategoryUnitRepository, UnitService unitService) {
        this.budgetCategoryRepository = budgetCategoryRepository;
        this.budgetCategoryUnitRepository = budgetCategoryUnitRepository;
        this.subBudgetCategoryRepository = subBudgetCategoryRepository;
        this.subBudgetCategoryUnitRepository = subBudgetCategoryUnitRepository;
        this.unitService = unitService;
    }

    public List<UnitShare> calculateQuotas(Long budgetId) {
        List<BudgetCategory> categories = budgetCategoryRepository.findByBudgetId(budgetId);
        Map<String, Integer> annualByUnit = new LinkedHashMap<>();
        for (BudgetCategory category : categories) {
            List<UnitResponse> units = resolveUnitsForCategory(category);
            BigDecimal categoryPermillage = units.stream().map(UnitResponse::permillage).reduce(BigDecimal.ZERO, BigDecimal::add);
            for (UnitResponse unit : units) {
                int share = BigDecimal.valueOf(category.getAmountCents())
                        .multiply(unit.permillage())
                        .divide(categoryPermillage, 0, RoundingMode.HALF_UP)
                        .intValue();
                annualByUnit.merge(unit.code(), share, Integer::sum);
            }
        }

        
        List<UnitShare> shares = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : annualByUnit.entrySet()) {
            int monthlyCents = BigDecimal.valueOf(entry.getValue()).divide(BigDecimal.valueOf(12), 0, RoundingMode.HALF_UP).intValue();
            shares.add(new UnitShare(entry.getKey(), monthlyCents, entry.getValue()));
        }
        return shares;
    }

    public List<UnitShare> calculateSubBudgetQuotas(Long subBudgetId) {
        List<SubBudgetCategory> categories = subBudgetCategoryRepository.findBySubBudgetId(subBudgetId);
        Map<String, Integer> annualByUnit = new LinkedHashMap<>();
        for (SubBudgetCategory category : categories) {
            List<UnitResponse> units = resolveUnitsForSubBudgetCategory(category);
            BigDecimal categoryPermillage = units.stream().map(UnitResponse::permillage).reduce(BigDecimal.ZERO, BigDecimal::add);
            for (UnitResponse unit : units) {
                int share = BigDecimal.valueOf(category.getAmountCents())
                        .multiply(unit.permillage())
                        .divide(categoryPermillage, 0, RoundingMode.HALF_UP)
                        .intValue();
                annualByUnit.merge(unit.code(), share, Integer::sum);
            }
        }
        List<UnitShare> shares = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : annualByUnit.entrySet()) {
            int monthlyCents = BigDecimal.valueOf(entry.getValue()).divide(BigDecimal.valueOf(12), 0, RoundingMode.HALF_UP).intValue();
            shares.add(new UnitShare(entry.getKey(), monthlyCents, entry.getValue()));
        }
        return shares;
    }

    private List<UnitResponse> resolveUnitsForCategory(BudgetCategory category) {
        List<BudgetCategoryUnit> categoryUnits = budgetCategoryUnitRepository.findByBudgetCategoryId(category.getId());
        if (categoryUnits.isEmpty()) {
            return unitService.findActiveUnitResponses();
        }
        return categoryUnits.stream().map(item -> unitService.getByCodeResponse(item.getUnitCode())).toList();
    }

    private List<UnitResponse> resolveUnitsForSubBudgetCategory(SubBudgetCategory category) {
        List<SubBudgetCategoryUnit> categoryUnits = subBudgetCategoryUnitRepository.findBySubBudgetCategoryId(category.getId());
        if (categoryUnits.isEmpty()) {
            return unitService.findActiveUnitResponses();
        }
        return categoryUnits.stream().map(item -> unitService.getByCodeResponse(item.getUnitCode())).toList();
    }
}