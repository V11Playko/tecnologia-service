package com.bootcamp.tecnologia.r2dbc.repository;

import com.bootcamp.tecnologia.r2dbc.entity.CapacidadTecnologiaEntity;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface CapacidadTecnologiaR2dbcRepository extends ReactiveCrudRepository<CapacidadTecnologiaEntity, Long>,
        ReactiveQueryByExampleExecutor<CapacidadTecnologiaEntity> {
}
