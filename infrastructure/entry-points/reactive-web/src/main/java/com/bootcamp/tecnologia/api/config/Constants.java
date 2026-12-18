package com.bootcamp.tecnologia.api.config;

public final class Constants {

    private Constants() {
    }

    public static final String TECNOLOGIAS_PATH = "/api/v1/tecnologias";

    public static final String NOMBRE_OBLIGATORIO_MESSAGE = "El nombre de la tecnologia es obligatorio";
    public static final String NOMBRE_MUY_LARGO_MESSAGE = "El nombre de la tecnologia no puede pasar de 50 caracteres";
    public static final String DESCRIPCION_OBLIGATORIA_MESSAGE = "La descripcion de la tecnologia es obligatoria";
    public static final String DESCRIPCION_MUY_LARGA_MESSAGE = "La descripcion de la tecnologia no puede pasar de 90 caracteres";
    public static final String TECNOLOGIA_YA_EXISTE_MESSAGE = "Ya existe una tecnologia con ese nombre";
    public static final String CUERPO_INVALIDO_MESSAGE = "El cuerpo de la peticion no es valido";
    public static final String ERROR_INTERNO_MESSAGE = "Error interno del servidor";
}
