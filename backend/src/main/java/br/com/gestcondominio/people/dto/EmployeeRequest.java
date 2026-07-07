package br.com.gestcondominio.people.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record EmployeeRequest(
    @NotNull Long personId,
    @NotBlank String function,
    @NotNull BigDecimal wage,
    String description
) {}