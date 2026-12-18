package com.bootcamp.tecnologia.r2dbc.repository;

import com.bootcamp.tecnologia.r2dbc.entity.TecnologiaEntity;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface TecnologiaR2dbcRepository extends ReactiveCrudRepository<TecnologiaEntity, Long>,
        ReactiveQueryByExampleExecutor<TecnologiaEntity> {

    Mono<Boolean> existsByNombreIgnoreCase(String nombre);
}
