package com.bootcamp.tecnologia.api.handler;

import com.bootcamp.tecnologia.api.dto.request.LoginRequestDto;
import com.bootcamp.tecnologia.api.dto.request.RegistroRequestDto;
import com.bootcamp.tecnologia.api.dto.response.TokenResponseDto;
import com.bootcamp.tecnologia.api.mapper.IUsuarioRequestMapper;
import com.bootcamp.tecnologia.usecase.auth.AuthUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class AuthHandler {

    private final AuthUseCase authUseCase;
    private final IUsuarioRequestMapper usuarioRequestMapper;

    public Mono<ServerResponse> registrar(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(RegistroRequestDto.class)
                .map(usuarioRequestMapper::toUsuario)
                .flatMap(authUseCase::registrar)
                .then(ServerResponse.status(201).build());
    }

    public Mono<ServerResponse> login(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(LoginRequestDto.class)
                .flatMap(request -> authUseCase.login(request.getEmail(), request.getPassword()))
                .flatMap(token -> ServerResponse.ok().bodyValue(new TokenResponseDto(token)));
    }
}
