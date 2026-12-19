package com.bootcamp.tecnologia.api.config;

public final class Constants {

    private Constants() {
    }

    public static final String TECNOLOGIAS_PATH = "/api/v1/tecnologias";
    public static final String TECNOLOGIAS_EXISTENTES_PATH = TECNOLOGIAS_PATH + "/existentes";
    public static final String AUTH_REGISTRO_PATH = "/api/v1/auth/registro";
    public static final String AUTH_LOGIN_PATH = "/api/v1/auth/login";
    public static final String CAPACIDAD_TECNOLOGIAS_PATH = "/api/v1/capacidades/{idCapacidad}/tecnologias";
    public static final String CAPACIDADES_TECNOLOGIAS_PATH = "/api/v1/capacidades/tecnologias";
    public static final String CAPACIDADES_TECNOLOGIAS_ORDENADAS_PATH = CAPACIDADES_TECNOLOGIAS_PATH + "/ordenadas";

    public static final String NOMBRE_OBLIGATORIO_MESSAGE = "El nombre de la tecnologia es obligatorio";
    public static final String NOMBRE_MUY_LARGO_MESSAGE = "El nombre de la tecnologia no puede pasar de 50 caracteres";
    public static final String DESCRIPCION_OBLIGATORIA_MESSAGE = "La descripcion de la tecnologia es obligatoria";
    public static final String DESCRIPCION_MUY_LARGA_MESSAGE = "La descripcion de la tecnologia no puede pasar de 90 caracteres";
    public static final String TECNOLOGIA_YA_EXISTE_MESSAGE = "Ya existe una tecnologia con ese nombre";
    public static final String PAGINA_INVALIDA_MESSAGE = "page debe ser 0 o mayor y size debe ser 1 o mayor";
    public static final String DIRECCION_INVALIDA_MESSAGE = "direction debe ser asc o desc";
    public static final String NOMBRE_USUARIO_OBLIGATORIO_MESSAGE = "El nombre del usuario es obligatorio";
    public static final String EMAIL_INVALIDO_MESSAGE = "El email no es valido";
    public static final String PASSWORD_INVALIDA_MESSAGE = "La password debe tener minimo 8 caracteres";
    public static final String EMAIL_YA_EXISTE_MESSAGE = "Ya existe un usuario con ese email";
    public static final String CREDENCIALES_INVALIDAS_MESSAGE = "Email o password incorrectos";
    public static final String NO_AUTENTICADO_MESSAGE = "Token ausente, invalido o vencido";
    public static final String SIN_PERMISOS_MESSAGE = "No tiene permisos para esta operacion";
    public static final String PETICION_INVALIDA_MESSAGE = "La peticion no es valida";
    public static final String TECNOLOGIAS_REQUERIDAS_MESSAGE = "La lista de tecnologias es obligatoria";
    public static final String ERROR_INTERNO_MESSAGE = "Error interno del servidor";
}
