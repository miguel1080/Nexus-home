package br.com.gestcondominio.finance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record SubBudgetRequest(
    @NotNull Long budgetId,
    @NotBlank String name,
    @NotNull LocalDate budgetDate
) {}
