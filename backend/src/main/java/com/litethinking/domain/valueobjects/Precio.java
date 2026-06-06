package com.litethinking.domain.valueobjects;

import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@EqualsAndHashCode
public final class Precio {
    private final BigDecimal valor;

    public Precio(BigDecimal valor) {
        if (valor == null) {
            throw new IllegalArgumentException("El precio no puede ser nulo");
        }
        if (valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.valor = valor.setScale(2, java.math.RoundingMode.HALF_UP);
    }

    @Override
    public String toString() {
        return valor.toPlainString();
    }
}
