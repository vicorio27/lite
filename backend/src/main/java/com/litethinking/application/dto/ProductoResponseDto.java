package com.litethinking.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductoResponseDto {
    private String codigo;
    private String nombre;
    private String caracteristicas;
    private BigDecimal precioCop;
    private BigDecimal precioUsd;
    private BigDecimal precioEur;
    private String nitEmpresa;
    private String nombreEmpresa;
}
