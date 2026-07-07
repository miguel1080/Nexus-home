package br.com.gestcondominio.finance.dto;

public record BudgetUnitResponse(
    Long id,
    Long budgetId,
    String unitCode
) {}
