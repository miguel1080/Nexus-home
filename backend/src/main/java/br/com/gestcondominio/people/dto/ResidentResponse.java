package br.com.gestcondominio.people.dto;

public record ResidentResponse(
    Long id,
    Long personId,
    String personName,
    String personCpf,
    String personEmail
) {}