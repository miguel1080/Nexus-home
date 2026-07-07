package br.com.gestcondominio.people.dto;

import java.math.BigDecimal;

public record EmployeeResponse(
    Long id,
    Long personId,
    String personName,
    String function,
    BigDecimal wage,
    String description
) {}