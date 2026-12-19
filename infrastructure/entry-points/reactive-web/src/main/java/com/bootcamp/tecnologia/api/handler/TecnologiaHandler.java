package com.bootcamp.tecnologia.api.handler;

import com.bootcamp.tecnologia.api.dto.request.TecnologiaRequestDto;
import com.bootcamp.tecnologia.api.mapper.ITecnologiaRequestMapper;
import com.bootcamp.tecnologia.usecase.tecnologia.TecnologiaUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import org.springframework.web.server.ServerWebInputException;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class TecnologiaHandler {

    private static final String IDS_PARAM = "ids";

    private final TecnologiaUseCase tecnologiaUseCase;
    private final ITecnologiaRequestMapper tecnologiaRequestMapper;

    public Mono<ServerResponse> registrarTecnologia(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(TecnologiaRequestDto.class)
                .map(tecnologiaRequestMapper::toTecnologia)
                .flatMap(tecnologiaUseCase::registrar)
                .then(ServerResponse.status(201).build());
    }

    public Mono<ServerResponse> consultarTecnologiasExistentes(ServerRequest serverRequest) {
        return Mono.fromCallable(() -> leerIds(serverRequest))
                .flatMapMany(tecnologiaUseCase::consultarExistentes)
                .collectList()
                .flatMap(existentes -> ServerResponse.ok().bodyValue(existentes));
    }

    private List<Long> leerIds(ServerRequest serverRequest) {
        String ids = serverRequest.queryParam(IDS_PARAM)
                .orElseThrow(() -> new ServerWebInputException(IDS_PARAM));
        try {
            return Arrays.stream(ids.split(",")).map(String::trim).map(Long::valueOf).toList();
        } catch (NumberFormatException e) {
            throw new ServerWebInputException(IDS_PARAM);
        }
    }
}
