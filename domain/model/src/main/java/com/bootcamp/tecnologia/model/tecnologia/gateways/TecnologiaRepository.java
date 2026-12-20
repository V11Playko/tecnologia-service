package com.bootcamp.tecnologia.model.tecnologia.gateways;

import com.bootcamp.tecnologia.model.tecnologia.Tecnologia;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface TecnologiaRepository {
    Mono<Tecnologia> save(Tecnologia tecnologia);

    Mono<Boolean> existsByNombre(String nombre);

    Flux<Long> findIdsExistentes(List<Long> ids);

    // Borra solo las tecnologias que ya no tiene ninguna capacidad
    Mono<Void> deleteSinUso(List<Long> ids);
}
