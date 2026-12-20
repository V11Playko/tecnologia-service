package com.bootcamp.tecnologia.r2dbc.repository;

import com.bootcamp.tecnologia.r2dbc.entity.TecnologiaEntity;
import org.springframework.data.r2dbc.repository.Modifying;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

import java.util.List;

public interface TecnologiaR2dbcRepository extends ReactiveCrudRepository<TecnologiaEntity, Long>,
        ReactiveQueryByExampleExecutor<TecnologiaEntity> {

    Mono<Boolean> existsByNombreIgnoreCase(String nombre);

    @Modifying
    @Query("""
            DELETE FROM tecnologias t
            WHERE t.id IN (:ids)
            AND NOT EXISTS (SELECT 1 FROM capacidad_tecnologias ct WHERE ct.id_tecnologia = t.id)
            """)
    Mono<Integer> deleteSinUso(@Param("ids") List<Long> ids);
}
