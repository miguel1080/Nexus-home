package br.com.gestcondominio.billing.reports.dto;

import java.time.LocalDate;

public record DebitNoticeReportData(
    Long debitNoticeId,
    String unitCode,
    Integer month,
    Integer amountCents,
    Integer totalDebtCents,
    LocalDate issueDate,
    LocalDate dueDate,
    String description,
    Boolean settled
) {}
