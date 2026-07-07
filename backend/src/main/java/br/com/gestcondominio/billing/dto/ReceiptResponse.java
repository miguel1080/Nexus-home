package br.com.gestcondominio.billing.dto;

import java.time.LocalDate;
import java.util.List;

public record ReceiptResponse(
    Long id,
    LocalDate receiptDate,
    Integer totalCents,
    List<ReceiptLineResponse> lines
) {
    public record ReceiptLineResponse(
        Long id,
        Long debitNoticeId,
        Integer paidCents,
        String description
    ) {}
}
