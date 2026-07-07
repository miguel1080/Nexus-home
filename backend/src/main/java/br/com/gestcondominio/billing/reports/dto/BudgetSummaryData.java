package br.com.gestcondominio.billing.reports.dto;

public record BudgetSummaryData(
    String categoryName,
    Integer totalBudgeted
) {}