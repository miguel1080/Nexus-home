package br.com.gestcondominio.billing.dto;

public record DebtSummaryResponse(
    String unitCode,
    Integer billedCents,
    Integer paidCents,
    Integer debtCents
) {}
