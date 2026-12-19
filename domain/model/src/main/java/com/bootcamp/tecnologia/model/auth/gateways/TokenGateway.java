package com.bootcamp.tecnologia.model.auth.gateways;

import com.bootcamp.tecnologia.model.usuario.Usuario;

public interface TokenGateway {
    String generar(Usuario usuario);
}
