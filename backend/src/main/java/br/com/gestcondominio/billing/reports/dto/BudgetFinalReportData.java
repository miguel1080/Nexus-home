package br.com.gestcondominio.billing.reports.dto;

public record BudgetFinalReportData(
    Integer budgetYear,
    String budgetVersion,
    Integer totalBudgetedCents,
    Integer totalExpensedCents,
    Integer remainingCents,
    String status
) {}
