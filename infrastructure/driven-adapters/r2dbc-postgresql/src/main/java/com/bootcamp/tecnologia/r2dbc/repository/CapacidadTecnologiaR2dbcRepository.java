package com.bootcamp.tecnologia.r2dbc.repository;

import com.bootcamp.tecnologia.r2dbc.entity.CapacidadTecnologiaEntity;
import com.bootcamp.tecnologia.r2dbc.entity.TecnologiaDeCapacidadRow;
import org.springframework.data.r2dbc.repository.Modifying;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface CapacidadTecnologiaR2dbcRepository extends ReactiveCrudRepository<CapacidadTecnologiaEntity, Long>,
        ReactiveQueryByExampleExecutor<CapacidadTecnologiaEntity> {

    @Query("""
            SELECT ct.id_capacidad AS id_capacidad, t.id AS id_tecnologia, t.nombre AS nombre
            FROM capacidad_tecnologias ct
            JOIN tecnologias t ON t.id = ct.id_tecnologia
            WHERE ct.id_capacidad IN (:idsCapacidad)
            ORDER BY ct.id_capacidad, t.nombre
            """)
    Flux<TecnologiaDeCapacidadRow> findFilasByCapacidades(@Param("idsCapacidad") List<Long> idsCapacidad);

    @Query("""
            SELECT id_capacidad FROM capacidad_tecnologias
            GROUP BY id_capacidad
            ORDER BY COUNT(*) ASC, id_capacidad ASC
            LIMIT :size OFFSET :offset
            """)
    Flux<Long> findIdsCapacidadOrdenadasPorCantidadAsc(@Param("size") int size, @Param("offset") long offset);

    @Query("""
            SELECT id_capacidad FROM capacidad_tecnologias
            GROUP BY id_capacidad
            ORDER BY COUNT(*) DESC, id_capacidad ASC
            LIMIT :size OFFSET :offset
            """)
    Flux<Long> findIdsCapacidadOrdenadasPorCantidadDesc(@Param("size") int size, @Param("offset") long offset);

    @Query("SELECT DISTINCT id_tecnologia FROM capacidad_tecnologias WHERE id_capacidad IN (:idsCapacidad)")
    Flux<Long> findIdsTecnologiaByCapacidades(@Param("idsCapacidad") List<Long> idsCapacidad);

    @Modifying
    @Query("DELETE FROM capacidad_tecnologias WHERE id_capacidad IN (:idsCapacidad)")
    Mono<Integer> deleteByCapacidades(@Param("idsCapacidad") List<Long> idsCapacidad);
}
