package br.com.gestcondominio.finance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BudgetUnitRequest(
    @NotNull Long budgetId,
    @NotBlank String unitCode
) {}
