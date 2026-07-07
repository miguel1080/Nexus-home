package br.com.gestcondominio.operations.inventory.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record InventoryRequest(
    @NotBlank String name,
    @NotBlank String type
) {}