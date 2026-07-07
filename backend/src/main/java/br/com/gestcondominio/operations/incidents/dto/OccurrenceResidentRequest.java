package br.com.gestcondominio.operations.incidents.dto;

import jakarta.validation.constraints.NotNull;

public record OccurrenceResidentRequest(
    @NotNull Long occurrenceId,
    @NotNull Long residentId
) {}