package com.bootcamp.tecnologia.api.handler;

import com.bootcamp.tecnologia.api.dto.request.CapacidadTecnologiaRequestDto;
import com.bootcamp.tecnologia.usecase.capacidadtecnologia.CapacidadTecnologiaUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import org.springframework.web.server.ServerWebInputException;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class CapacidadTecnologiaHandler {

    private static final String ID_CAPACIDAD_VARIABLE = "idCapacidad";

    private final CapacidadTecnologiaUseCase capacidadTecnologiaUseCase;

    public Mono<ServerResponse> asociarTecnologias(ServerRequest serverRequest) {
        return Mono.fromCallable(() -> leerIdCapacidad(serverRequest))
                .flatMap(idCapacidad -> serverRequest.bodyToMono(CapacidadTecnologiaRequestDto.class)
                        .flatMap(request -> capacidadTecnologiaUseCase.asociar(idCapacidad, request.getIdsTecnologias())))
                .then(ServerResponse.status(201).build());
    }

    private Long leerIdCapacidad(ServerRequest serverRequest) {
        try {
            return Long.valueOf(serverRequest.pathVariable(ID_CAPACIDAD_VARIABLE));
        } catch (NumberFormatException e) {
            throw new ServerWebInputException(ID_CAPACIDAD_VARIABLE);
        }
    }
}
