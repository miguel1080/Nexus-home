package br.com.gestcondominio.finance.dto;

public record BudgetObservationResponse(
    Long id,
    Long budgetId,
    String unitCode,
    String description
) {}
