package br.com.gestcondominio.operations.incidents.dto;

import java.time.LocalDate;

public record OccurrenceResponse(
    Long id,
    String name,
    String description,
    LocalDate vality,
    String type
) {}