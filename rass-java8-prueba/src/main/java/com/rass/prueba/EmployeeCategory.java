package com.rass.prueba;

import java.util.Locale;

public enum EmployeeCategory {
    A, B, C;

    public static EmployeeCategory from(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException("Categoría inválida");
        }
        String normalized = raw.trim().toUpperCase(Locale.ROOT);
        for (EmployeeCategory value : values()) {
            if (value.name().equals(normalized)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Categoría inválida: " + raw);
    }
}
