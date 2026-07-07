package br.com.gestcondominio.billing.dto;

import java.time.LocalDate;

public record DebitNoticeResponse(
    Long id,
    Long budgetId,
    Integer budgetYear,
    Long subBudgetId,
    String subBudgetName,
    String type,
    String unitCode,
    Integer month,
    Integer amountCents,
    Integer totalDebtCents,
    LocalDate issueDate,
    LocalDate dueDate,
    String description,
    boolean settled
) {}
