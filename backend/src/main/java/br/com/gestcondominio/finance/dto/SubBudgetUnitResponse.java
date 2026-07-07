package br.com.gestcondominio.finance.dto;

public record SubBudgetUnitResponse(
    Long id,
    Long subBudgetId,
    String unitCode
) {}
