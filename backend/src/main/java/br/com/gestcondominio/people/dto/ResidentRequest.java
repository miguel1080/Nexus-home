package br.com.gestcondominio.people.dto;

import jakarta.validation.constraints.NotNull;

public record ResidentRequest(
    @NotNull Long personId
) {}