package com.litethinking.domain.valueobjects;

import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode
public final class Stock {
    private final int valor;

    public Stock(int valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        this.valor = valor;
    }

    public Stock incrementar(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad a incrementar no puede ser negativa");
        }
        return new Stock(this.valor + cantidad);
    }

    public Stock decrementar(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad a decrementar no puede ser negativa");
        }
        if (cantidad > this.valor) {
            throw new IllegalArgumentException("No hay suficiente stock disponible");
        }
        return new Stock(this.valor - cantidad);
    }

    @Override
    public String toString() {
        return String.valueOf(valor);
    }
}
