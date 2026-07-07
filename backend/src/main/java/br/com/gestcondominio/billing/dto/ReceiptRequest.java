package br.com.gestcondominio.billing.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import java.util.List;

public record ReceiptRequest(
    List<ReceiptLineItem> lines
) {
    public record ReceiptLineItem(
        @NotNull Long debitNoticeId,
        @NotNull @Min(1) Integer paidCents,
        @NotBlank String description
    ) {}
}
