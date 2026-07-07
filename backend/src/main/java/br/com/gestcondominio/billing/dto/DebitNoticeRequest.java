package br.com.gestcondominio.billing.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record DebitNoticeRequest(
    @NotNull Long budgetId,
    Long subBudgetId,
    @NotBlank String type,
    @NotBlank String unitCode,
    @NotNull Integer month,
    @NotNull Integer amountCents,
    @NotNull LocalDate issueDate,
    @NotNull LocalDate dueDate,
    @NotBlank String description
) {}
