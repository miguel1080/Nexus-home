package br.com.gestcondominio.finance.dto;

import jakarta.validation.constraints.NotBlank;

public record ExpenseCategoryRequest(
    @NotBlank String name
) {}
