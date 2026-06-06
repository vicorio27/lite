package com.litethinking.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductoRequestDto {
    @NotBlank(message = "El código es obligatorio")
    @Size(max = 20, message = "El código no puede exceder 20 caracteres")
    private String codigo;
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 150, message = "El nombre no puede exceder 150 caracteres")
    private String nombre;
    @Size(max = 5000, message = "Las características no pueden exceder 5000 caracteres")
    private String caracteristicas;
    @NotNull(message = "El precio COP es obligatorio")
    @PositiveOrZero(message = "El precio COP no puede ser negativo")
    private BigDecimal precioCop;
    @NotNull(message = "El precio USD es obligatorio")
    @PositiveOrZero(message = "El precio USD no puede ser negativo")
    private BigDecimal precioUsd;
    @NotNull(message = "El precio EUR es obligatorio")
    @PositiveOrZero(message = "El precio EUR no puede ser negativo")
    private BigDecimal precioEur;
    @NotBlank(message = "El NIT de la empresa es obligatorio")
    private String nitEmpresa;
}
