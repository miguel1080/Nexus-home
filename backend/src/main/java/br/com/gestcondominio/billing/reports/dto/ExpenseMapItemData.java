package br.com.gestcondominio.billing.reports.dto;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record ExpenseMapItemData(
    String categoryName,
    Integer budgetedCents,
    Integer actualCents,
    Integer differenceCents,
    BigDecimal percentage
) {
    public ExpenseMapItemData(String categoryName, Integer budgetedCents, Integer actualCents) {
        this(categoryName, budgetedCents, actualCents,
             budgetedCents - actualCents,
             budgetedCents > 0
                 ? BigDecimal.valueOf(actualCents)
                     .multiply(BigDecimal.valueOf(100))
                     .divide(BigDecimal.valueOf(budgetedCents), 2, RoundingMode.HALF_UP)
                 : BigDecimal.ZERO);
    }
}
