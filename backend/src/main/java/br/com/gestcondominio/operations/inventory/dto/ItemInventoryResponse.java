package br.com.gestcondominio.operations.inventory.dto;

import java.math.BigDecimal;

public record ItemInventoryResponse(
    Long id,
    String name,
    String description,
    Integer quantity,
    BigDecimal value,
    String situation,
    Long inventoryId,
    String inventoryName
) {}