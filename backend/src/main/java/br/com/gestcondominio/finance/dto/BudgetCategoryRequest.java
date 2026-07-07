package br.com.gestcondominio.finance.dto;

import jakarta.validation.constraints.NotNull;

public record BudgetCategoryRequest(
    @NotNull Long budgetId,
    @NotNull Long categoryId,
    @NotNull Integer amountCents
) {}
