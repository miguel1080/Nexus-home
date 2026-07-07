package br.com.gestcondominio.finance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SubBudgetCategoryRequest(
    @NotNull Long subBudgetId,
    @NotNull Long categoryId,
    @NotBlank String description,
    @NotNull Integer amountCents
) {}
