package com.bootcamp.tecnologia.api.handler;

import com.bootcamp.tecnologia.api.dto.request.CapacidadTecnologiaRequestDto;
import com.bootcamp.tecnologia.api.mapper.ITecnologiasDeCapacidadResponseMapper;
import com.bootcamp.tecnologia.model.capacidadtecnologia.Direccion;
import com.bootcamp.tecnologia.model.exception.PaginaInvalidaException;
import com.bootcamp.tecnologia.usecase.capacidadtecnologia.CapacidadTecnologiaUseCase;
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
public class CapacidadTecnologiaHandler {

    private static final String ID_CAPACIDAD_VARIABLE = "idCapacidad";

    private static final String IDS_CAPACIDAD_PARAM = "idsCapacidad";
    private static final String PAGE_PARAM = "page";
    private static final String SIZE_PARAM = "size";
    private static final String DIRECTION_PARAM = "direction";

    private final CapacidadTecnologiaUseCase capacidadTecnologiaUseCase;
    private final ITecnologiasDeCapacidadResponseMapper tecnologiasDeCapacidadResponseMapper;

    public Mono<ServerResponse> asociarTecnologias(ServerRequest serverRequest) {
        return Mono.fromCallable(() -> leerIdCapacidad(serverRequest))
                .flatMap(idCapacidad -> serverRequest.bodyToMono(CapacidadTecnologiaRequestDto.class)
                        .flatMap(request -> capacidadTecnologiaUseCase.asociar(idCapacidad, request.getIdsTecnologias())))
                .then(ServerResponse.status(201).build());
    }

    public Mono<ServerResponse> consultarTecnologiasPorCapacidades(ServerRequest serverRequest) {
        return Mono.fromCallable(() -> leerIdsCapacidad(serverRequest))
                .flatMapMany(capacidadTecnologiaUseCase::consultarPorCapacidades)
                .map(tecnologiasDeCapacidadResponseMapper::toResponse)
                .collectList()
                .flatMap(respuesta -> ServerResponse.ok().bodyValue(respuesta));
    }

    public Mono<ServerResponse> liberarTecnologias(ServerRequest serverRequest) {
        return Mono.fromCallable(() -> leerIdsCapacidad(serverRequest))
                .flatMap(capacidadTecnologiaUseCase::liberar)
                .then(ServerResponse.noContent().build());
    }

    public Mono<ServerResponse> consultarCapacidadesOrdenadasPorCantidad(ServerRequest serverRequest) {
        return Mono.fromCallable(() -> Direccion.desde(serverRequest.queryParam(DIRECTION_PARAM).orElse("asc")))
                .flatMapMany(direccion -> capacidadTecnologiaUseCase.consultarOrdenadasPorCantidad(direccion,
                        leerEntero(serverRequest, PAGE_PARAM, "0"), leerEntero(serverRequest, SIZE_PARAM, "10")))
                .map(tecnologiasDeCapacidadResponseMapper::toResponse)
                .collectList()
                .flatMap(respuesta -> ServerResponse.ok().bodyValue(respuesta));
    }

    private List<Long> leerIdsCapacidad(ServerRequest serverRequest) {
        String ids = serverRequest.queryParam(IDS_CAPACIDAD_PARAM).orElse("");
        if (ids.isBlank()) {
            return List.of();
        }
        try {
            return Arrays.stream(ids.split(",")).map(String::trim).map(Long::valueOf).toList();
        } catch (NumberFormatException e) {
            throw new ServerWebInputException(IDS_CAPACIDAD_PARAM);
        }
    }

    private int leerEntero(ServerRequest serverRequest, String nombre, String valorPorDefecto) {
        try {
            return Integer.parseInt(serverRequest.queryParam(nombre).orElse(valorPorDefecto));
        } catch (NumberFormatException e) {
            throw new PaginaInvalidaException();
        }
    }

    private Long leerIdCapacidad(ServerRequest serverRequest) {
        try {
            return Long.valueOf(serverRequest.pathVariable(ID_CAPACIDAD_VARIABLE));
        } catch (NumberFormatException e) {
            throw new ServerWebInputException(ID_CAPACIDAD_VARIABLE);
        }
    }
}
