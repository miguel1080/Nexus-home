package br.com.gestcondominio.billing.dto;

public record UnitQuotaResponse(
    Long id,
    Long budgetId,
    String unitCode,
    Integer monthlyCents,
    Integer annualCents
) {}
