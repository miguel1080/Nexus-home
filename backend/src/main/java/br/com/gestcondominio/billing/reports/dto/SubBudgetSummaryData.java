package br.com.gestcondominio.billing.reports.dto;

public record SubBudgetSummaryData(
    String subBudgetName,
    String unitCode,
    Integer totalExtraQuota
) {}