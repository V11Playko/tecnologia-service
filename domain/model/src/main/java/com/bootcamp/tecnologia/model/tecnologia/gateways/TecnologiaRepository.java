package com.bootcamp.tecnologia.model.tecnologia.gateways;

import com.bootcamp.tecnologia.model.tecnologia.Tecnologia;
import reactor.core.publisher.Mono;

public interface TecnologiaRepository {
    Mono<Tecnologia> save(Tecnologia tecnologia);

    Mono<Boolean> existsByNombre(String nombre);
}
