package com.litethinking.domain.model;

import com.litethinking.domain.valueobjects.CodigoProducto;
import com.litethinking.domain.valueobjects.Precio;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Producto {
    private CodigoProducto codigo;
    private String nombre;
    private String caracteristicas;
    private Precio precioCop;
    private Precio precioUsd;
    private Precio precioEur;
    private Empresa empresa;
}
