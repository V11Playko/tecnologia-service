package com.bootcamp.tecnologia.model.usuario;

public enum Rol {
    ADMIN(1L),
    PERSONA(2L);

    private final Long id;

    Rol(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public static Rol desdeId(Long id) {
        for (Rol rol : values()) {
            if (rol.id.equals(id)) {
                return rol;
            }
        }
        throw new IllegalArgumentException("Rol desconocido: " + id);
    }
}
