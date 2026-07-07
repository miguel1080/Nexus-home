package br.com.gestcondominio.finance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SubBudgetUnitRequest(
    @NotNull Long subBudgetId,
    @NotBlank String unitCode
) {}
