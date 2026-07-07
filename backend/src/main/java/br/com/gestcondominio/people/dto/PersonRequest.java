package br.com.gestcondominio.people.dto;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public record PersonRequest(
    @NotBlank String name,
    String email,
    String cpf,
    LocalDate dateOfBirth
) {}