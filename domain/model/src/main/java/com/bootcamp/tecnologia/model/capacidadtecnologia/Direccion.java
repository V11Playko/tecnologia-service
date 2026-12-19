package com.bootcamp.tecnologia.model.capacidadtecnologia;

import com.bootcamp.tecnologia.model.exception.DireccionInvalidaException;

public enum Direccion {
    ASC,
    DESC;

    public static Direccion desde(String valor) {
        for (Direccion direccion : values()) {
            if (direccion.name().equalsIgnoreCase(valor)) {
                return direccion;
            }
        }
        throw new DireccionInvalidaException();
    }
}
