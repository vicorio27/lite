package com.litethinking.domain.valueobjects;

import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode
public final class CodigoProducto {
    private final String valor;

    public CodigoProducto(String valor) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("El código de producto no puede estar vacío");
        }
        if (valor.length() > 20) {
            throw new IllegalArgumentException("El código no puede exceder 20 caracteres");
        }
        this.valor = valor.trim();
    }

    @Override
    public String toString() {
        return valor;
    }
}
