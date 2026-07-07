package br.com.gestcondominio.condominium.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record UnitRequest(
    @NotBlank String code,
    Integer num,
    String street,
    String block,
    String situation,
    @NotNull @Digits(integer = 6, fraction = 4) BigDecimal permillage,
    boolean active,
    @NotBlank String type,
    @NotNull Long condominiumId,
    @NotNull Long residentId
) {}