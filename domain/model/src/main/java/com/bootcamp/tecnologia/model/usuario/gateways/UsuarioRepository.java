package com.bootcamp.tecnologia.model.usuario.gateways;

import com.bootcamp.tecnologia.model.usuario.Usuario;
import reactor.core.publisher.Mono;

public interface UsuarioRepository {
    Mono<Usuario> save(Usuario usuario);

    Mono<Usuario> findByEmail(String email);

    Mono<Boolean> existsByEmail(String email);
}
