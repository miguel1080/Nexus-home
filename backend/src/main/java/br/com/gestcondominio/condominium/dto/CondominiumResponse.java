package br.com.gestcondominio.condominium.dto;

public record CondominiumResponse(
    Long id,
    String name,
    String address,
    String postalCode,
    String city,
    String phone,
    String mobile,
    String email,
    String taxNumber
) {}
