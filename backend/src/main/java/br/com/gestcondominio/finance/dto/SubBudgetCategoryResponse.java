package br.com.gestcondominio.finance.dto;

public record SubBudgetCategoryResponse(
    Long id,
    Long subBudgetId,
    Long categoryId,
    String categoryName,
    String description,
    Integer amountCents
) {}
