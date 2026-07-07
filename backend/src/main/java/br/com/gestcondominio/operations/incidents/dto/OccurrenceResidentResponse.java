package br.com.gestcondominio.operations.incidents.dto;

public record OccurrenceResidentResponse(
    Long id,
    Long occurrenceId,
    String occurrenceName,
    Long residentId,
    String residentName
) {}