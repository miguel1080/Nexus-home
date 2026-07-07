package br.com.gestcondominio.people.dto;

import java.time.LocalDate;

public record PersonResponse(
    Long id,
    String name,
    String email,
    String cpf,
    LocalDate dateOfBirth
) {}