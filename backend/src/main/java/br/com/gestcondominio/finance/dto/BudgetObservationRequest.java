package br.com.gestcondominio.finance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BudgetObservationRequest(
    @NotNull Long budgetId,
    @NotBlank String unitCode,
    @NotBlank String description
) {}
