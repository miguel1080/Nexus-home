package br.com.gestcondominio.people.dto;

public record DependentResponse(
    Long id,
    Long residentId,
    Long personId,
    String personName,
    String classification
) {}