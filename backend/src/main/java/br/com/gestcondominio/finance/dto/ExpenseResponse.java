package br.com.gestcondominio.finance.dto;

import java.time.LocalDate;

public record ExpenseResponse(
    Long id,
    Long budgetId,
    Long categoryId,
    String categoryName,
    String description,
    Integer amountCents,
    LocalDate expenseDate
) {}
