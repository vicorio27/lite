package com.litethinking.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrdenDetalle {
    private Long id;
    private Orden orden;
    private Producto producto;
    private int cantidad;
    private BigDecimal precioUnitario;
}
