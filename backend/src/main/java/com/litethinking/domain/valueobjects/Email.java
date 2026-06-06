package com.litethinking.domain.valueobjects;

import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode
public final class Email {
    private final String valor;
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    public Email(String valor) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("El email no puede estar vacío");
        }
        String trimmed = valor.trim();
        if (!trimmed.matches(EMAIL_REGEX)) {
            throw new IllegalArgumentException("El email no tiene un formato válido");
        }
        if (trimmed.length() > 150) {
            throw new IllegalArgumentException("El email no puede exceder 150 caracteres");
        }
        this.valor = trimmed.toLowerCase();
    }

    @Override
    public String toString() {
        return valor;
    }
}
