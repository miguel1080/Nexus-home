package br.com.gestcondominio.billing.reports.dto;

import java.time.LocalDate;

public record ReceiptSummaryData(
    Long receiptId,
    LocalDate date,
    String unitCode,
    Integer amount,
    String status
) {}