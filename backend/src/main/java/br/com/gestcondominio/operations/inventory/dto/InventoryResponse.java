package br.com.gestcondominio.operations.inventory.dto;

public record InventoryResponse(
    Long id,
    String name,
    String type
) {}