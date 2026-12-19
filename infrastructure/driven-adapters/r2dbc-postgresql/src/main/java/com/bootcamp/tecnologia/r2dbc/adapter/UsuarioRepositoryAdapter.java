package com.bootcamp.tecnologia.r2dbc.adapter;

import com.bootcamp.tecnologia.model.usuario.Rol;
import com.bootcamp.tecnologia.model.usuario.Usuario;
import com.bootcamp.tecnologia.model.usuario.gateways.UsuarioRepository;
import com.bootcamp.tecnologia.r2dbc.entity.UsuarioEntity;
import com.bootcamp.tecnologia.r2dbc.repository.UsuarioR2dbcRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
@RequiredArgsConstructor
public class UsuarioRepositoryAdapter implements UsuarioRepository {

    private final UsuarioR2dbcRepository repository;

    @Override
    public Mono<Usuario> save(Usuario usuario) {
        return repository.save(toEntity(usuario)).map(this::toModel);
    }

    @Override
    public Mono<Usuario> findByEmail(String email) {
        return repository.findByEmailIgnoreCase(email).map(this::toModel);
    }

    @Override
    public Mono<Boolean> existsByEmail(String email) {
        return repository.existsByEmailIgnoreCase(email);
    }

    private UsuarioEntity toEntity(Usuario usuario) {
        return UsuarioEntity.builder()
                .id(usuario.getId())
                .nombre(usuario.getNombre())
                .email(usuario.getEmail())
                .password(usuario.getPassword())
                .idRol(usuario.getRol().getId())
                .build();
    }

    private Usuario toModel(UsuarioEntity entity) {
        return Usuario.builder()
                .id(entity.getId())
                .nombre(entity.getNombre())
                .email(entity.getEmail())
                .password(entity.getPassword())
                .rol(Rol.desdeId(entity.getIdRol()))
                .build();
    }
}
