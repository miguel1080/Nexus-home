package br.com.gestcondominio.operations.incidents.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record OccurrenceRequest(
    @NotBlank String name,
    String description,
    @NotNull LocalDate vality,
    @NotBlank String type
) {}