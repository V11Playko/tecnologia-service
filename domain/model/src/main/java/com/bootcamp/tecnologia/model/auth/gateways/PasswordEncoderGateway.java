package com.bootcamp.tecnologia.model.auth.gateways;

public interface PasswordEncoderGateway {
    String encode(String password);

    boolean matches(String password, String passwordCodificado);
}
