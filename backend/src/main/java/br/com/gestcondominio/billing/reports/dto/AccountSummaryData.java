package br.com.gestcondominio.billing.reports.dto;

public record AccountSummaryData(
    String month,
    Integer totalRevenues,
    Integer totalExpenses,
    Integer balance
) {}