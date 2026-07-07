package br.com.gestcondominio.finance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record BudgetRequest(
    @NotNull Integer year,
    @NotBlank String version,
    @NotNull LocalDate budgetDate
) {}
