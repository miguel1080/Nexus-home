package br.com.gestcondominio.billing.reports.dto;

import java.time.LocalDate;

public record ReceiptReportData(
    Long receiptId,
    LocalDate receiptDate,
    Integer totalCents,
    String linesDescription
) {}
