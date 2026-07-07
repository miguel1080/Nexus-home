package br.com.gestcondominio.finance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record ExpenseRequest(
    @NotNull Long budgetId,
    @NotNull Long categoryId,
    @NotBlank String description,
    @NotNull Integer amountCents,
    @NotNull LocalDate expenseDate
) {}
