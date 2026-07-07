package br.com.gestcondominio.operations.inventory.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record ItemInventoryRequest(
    @NotBlank String name,
    String description,
    @NotNull Integer quantity,
    @NotNull BigDecimal value,
    @NotBlank String situation,
    @NotNull Long inventoryId
) {}