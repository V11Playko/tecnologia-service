package com.bootcamp.tecnologia.r2dbc.adapter;

import com.bootcamp.tecnologia.model.capacidadtecnologia.CapacidadTecnologia;
import com.bootcamp.tecnologia.model.capacidadtecnologia.Direccion;
import com.bootcamp.tecnologia.model.capacidadtecnologia.TecnologiasDeCapacidad;
import com.bootcamp.tecnologia.model.capacidadtecnologia.gateways.CapacidadTecnologiaRepository;
import com.bootcamp.tecnologia.model.tecnologia.Tecnologia;
import com.bootcamp.tecnologia.r2dbc.entity.CapacidadTecnologiaEntity;
import com.bootcamp.tecnologia.r2dbc.entity.TecnologiaDeCapacidadRow;
import com.bootcamp.tecnologia.r2dbc.helper.ReactiveAdapterOperations;
import com.bootcamp.tecnologia.r2dbc.repository.CapacidadTecnologiaR2dbcRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Repository
public class CapacidadTecnologiaRepositoryAdapter extends ReactiveAdapterOperations<CapacidadTecnologia, CapacidadTecnologiaEntity, Long, CapacidadTecnologiaR2dbcRepository>
        implements CapacidadTecnologiaRepository {

    private final TransactionalOperator transactionalOperator;

    public CapacidadTecnologiaRepositoryAdapter(CapacidadTecnologiaR2dbcRepository repository, ObjectMapper mapper,
                                                TransactionalOperator transactionalOperator) {
        super(repository, mapper, entity -> mapper.map(entity, CapacidadTecnologia.class));
        this.transactionalOperator = transactionalOperator;
    }

    @Override
    public Mono<Void> saveAll(List<CapacidadTecnologia> vinculos) {
        return transactionalOperator.transactional(saveAllEntities(Flux.fromIterable(vinculos)).then());
    }

    @Override
    public Flux<Long> findIdsTecnologiaByCapacidades(List<Long> idsCapacidad) {
        return repository.findIdsTecnologiaByCapacidades(idsCapacidad);
    }

    @Override
    public Mono<Void> deleteByCapacidades(List<Long> idsCapacidad) {
        return repository.deleteByCapacidades(idsCapacidad).then();
    }

    @Override
    public Flux<TecnologiasDeCapacidad> findTecnologiasByCapacidades(List<Long> idsCapacidad) {
        return repository.findFilasByCapacidades(idsCapacidad)
                .collectList()
                .flatMapMany(filas -> Flux.fromIterable(agrupar(filas, idsCapacidad)));
    }

    @Override
    public Flux<TecnologiasDeCapacidad> findPaginaOrdenadaPorCantidad(Direccion direccion, int page, int size) {
        long offset = (long) page * size;
        Flux<Long> ids = direccion == Direccion.ASC
                ? repository.findIdsCapacidadOrdenadasPorCantidadAsc(size, offset)
                : repository.findIdsCapacidadOrdenadasPorCantidadDesc(size, offset);
        return ids.collectList()
                .flatMapMany(orden -> orden.isEmpty()
                        ? Flux.empty()
                        : findTecnologiasByCapacidades(orden));
    }

    private List<TecnologiasDeCapacidad> agrupar(List<TecnologiaDeCapacidadRow> filas, List<Long> orden) {
        Map<Long, List<Tecnologia>> porCapacidad = new LinkedHashMap<>();
        orden.forEach(id -> porCapacidad.put(id, new ArrayList<>()));
        filas.forEach(fila -> porCapacidad.get(fila.getIdCapacidad())
                .add(new Tecnologia(fila.getIdTecnologia(), fila.getNombre(), null)));
        return porCapacidad.entrySet().stream()
                .filter(entrada -> !entrada.getValue().isEmpty())
                .map(entrada -> new TecnologiasDeCapacidad(entrada.getKey(), entrada.getValue()))
                .toList();
    }
}
