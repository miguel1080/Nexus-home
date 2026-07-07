package br.com.gestcondominio.condominium.dto;

import java.math.BigDecimal;

public record UnitResponse(
    Long id,
    String code,
    Integer num,
    String street,
    String block,
    String situation,
    BigDecimal permillage,
    boolean active,
    String type,
    Long condominiumId,
    String condominiumName,
    Long residentId,
    String residentName,
    String residentCpf,
    String email
) {}