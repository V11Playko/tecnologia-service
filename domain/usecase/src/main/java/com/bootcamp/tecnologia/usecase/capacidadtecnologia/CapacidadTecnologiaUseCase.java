package com.bootcamp.tecnologia.usecase.capacidadtecnologia;

import com.bootcamp.tecnologia.model.capacidadtecnologia.CapacidadTecnologia;
import com.bootcamp.tecnologia.model.capacidadtecnologia.Direccion;
import com.bootcamp.tecnologia.model.capacidadtecnologia.TecnologiasDeCapacidad;
import com.bootcamp.tecnologia.model.capacidadtecnologia.gateways.CapacidadTecnologiaRepository;
import com.bootcamp.tecnologia.model.exception.PaginaInvalidaException;
import com.bootcamp.tecnologia.model.exception.TecnologiasRequeridasException;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@RequiredArgsConstructor
public class CapacidadTecnologiaUseCase {

    private final CapacidadTecnologiaRepository capacidadTecnologiaRepository;

    // HU02: guarda los vinculos de una capacidad con sus tecnologias
    public Mono<Void> asociar(Long idCapacidad, List<Long> idsTecnologias) {
        if (idsTecnologias == null || idsTecnologias.isEmpty()) {
            return Mono.error(new TecnologiasRequeridasException());
        }
        List<CapacidadTecnologia> vinculos = idsTecnologias.stream()
                .map(idTecnologia -> CapacidadTecnologia.builder()
                        .idCapacidad(idCapacidad)
                        .idTecnologia(idTecnologia)
                        .build())
                .toList();
        return capacidadTecnologiaRepository.saveAll(vinculos);
    }

    // HU03: tecnologias de las capacidades pedidas
    public Flux<TecnologiasDeCapacidad> consultarPorCapacidades(List<Long> idsCapacidad) {
        if (idsCapacidad == null || idsCapacidad.isEmpty()) {
            return Flux.empty();
        }
        return capacidadTecnologiaRepository.findTecnologiasByCapacidades(idsCapacidad);
    }

    // HU03: pagina de capacidades ordenada por cantidad de tecnologias
    public Flux<TecnologiasDeCapacidad> consultarOrdenadasPorCantidad(Direccion direccion, int page, int size) {
        if (page < 0 || size < 1) {
            return Flux.error(new PaginaInvalidaException());
        }
        return capacidadTecnologiaRepository.findPaginaOrdenadaPorCantidad(direccion, page, size);
    }
}
