package br.com.gestcondominio.finance.dto;

import java.time.LocalDate;

public record BudgetResponse(
    Long id,
    Integer year,
    String version,
    LocalDate budgetDate,
    String status
) {}
