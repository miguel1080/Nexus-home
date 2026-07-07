package br.com.gestcondominio.condominium.dto;

import jakarta.validation.constraints.NotBlank;

public record CondominiumRequest(
    @NotBlank String name,
    @NotBlank String address,
    @NotBlank String postalCode,
    @NotBlank String city,
    String phone,
    String mobile,
    String email,
    String taxNumber
) {}
