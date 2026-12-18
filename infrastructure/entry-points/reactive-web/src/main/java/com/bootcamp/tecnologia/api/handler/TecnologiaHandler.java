package com.bootcamp.tecnologia.api.handler;

import com.bootcamp.tecnologia.api.dto.request.TecnologiaRequestDto;
import com.bootcamp.tecnologia.api.mapper.ITecnologiaRequestMapper;
import com.bootcamp.tecnologia.usecase.tecnologia.TecnologiaUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class TecnologiaHandler {

    private final TecnologiaUseCase tecnologiaUseCase;
    private final ITecnologiaRequestMapper tecnologiaRequestMapper;

    public Mono<ServerResponse> registrarTecnologia(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(TecnologiaRequestDto.class)
                .map(tecnologiaRequestMapper::toTecnologia)
                .flatMap(tecnologiaUseCase::registrar)
                .then(ServerResponse.status(201).build());
    }
}
