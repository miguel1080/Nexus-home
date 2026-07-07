package br.com.gestcondominio.billing.dto;

public record SubBudgetUnitQuotaResponse(
    Long id,
    Long subBudgetId,
    String unitCode,
    Integer monthlyCents,
    Integer annualCents
) {}
