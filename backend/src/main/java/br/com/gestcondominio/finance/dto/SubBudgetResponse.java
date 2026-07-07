package br.com.gestcondominio.finance.dto;

import java.time.LocalDate;

public record SubBudgetResponse(
    Long id,
    Long budgetId,
    String name,
    LocalDate budgetDate
) {}
