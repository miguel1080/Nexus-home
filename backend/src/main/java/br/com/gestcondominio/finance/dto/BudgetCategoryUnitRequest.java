package br.com.gestcondominio.finance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BudgetCategoryUnitRequest(
    @NotNull Long budgetCategoryId,
    @NotBlank String unitCode
) {}
