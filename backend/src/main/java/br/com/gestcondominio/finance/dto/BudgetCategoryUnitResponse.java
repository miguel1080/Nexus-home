package br.com.gestcondominio.finance.dto;

public record BudgetCategoryUnitResponse(
    Long id,
    Long budgetCategoryId,
    String unitCode
) {}
