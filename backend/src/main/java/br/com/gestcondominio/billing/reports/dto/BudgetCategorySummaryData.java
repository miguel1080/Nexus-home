package br.com.gestcondominio.billing.reports.dto;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record BudgetCategorySummaryData(
    String categoryName,
    Integer budgetedCents,
    Integer expensedCents,
    Integer balanceCents,
    BigDecimal percentage
) {
    public BudgetCategorySummaryData(String categoryName, Integer budgetedCents, Integer expensedCents) {
        this(categoryName, budgetedCents, expensedCents,
             budgetedCents - expensedCents,
             budgetedCents > 0
                 ? BigDecimal.valueOf(expensedCents)
                     .multiply(BigDecimal.valueOf(100))
                     .divide(BigDecimal.valueOf(budgetedCents), 2, RoundingMode.HALF_UP)
                 : BigDecimal.ZERO);
    }
}
