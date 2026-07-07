package br.com.gestcondominio.billing.reports.dto;

public record AttendanceSheetData(
    String unitCode,
    String residentName,
    String signatureLine
) {}