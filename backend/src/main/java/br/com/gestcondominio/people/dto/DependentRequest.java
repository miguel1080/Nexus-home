package br.com.gestcondominio.people.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DependentRequest(
    @NotNull Long residentId,
    @NotNull Long personId,
    @NotBlank String classification
) {}