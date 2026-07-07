package br.com.gestcondominio.finance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SubBudgetCategoryUnitRequest(
    @NotNull Long subBudgetCategoryId,
    @NotBlank String unitCode
) {}
