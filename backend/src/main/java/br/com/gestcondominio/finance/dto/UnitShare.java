package br.com.gestcondominio.finance.dto;

public record UnitShare(
    String unitCode,
    Integer monthlyCents,
    Integer annualCents
) {}
