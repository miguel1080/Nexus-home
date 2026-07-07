package br.com.gestcondominio.finance.dto;

public record BudgetCategoryResponse(
    Long id,
    Long budgetId,
    Long categoryId,
    String categoryName,
    Integer amountCents
) {}
