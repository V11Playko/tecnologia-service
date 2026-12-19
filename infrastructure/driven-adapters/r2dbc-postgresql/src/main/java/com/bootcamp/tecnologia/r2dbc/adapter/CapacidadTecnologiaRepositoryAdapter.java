package com.bootcamp.tecnologia.r2dbc.adapter;

import com.bootcamp.tecnologia.model.capacidadtecnologia.CapacidadTecnologia;
import com.bootcamp.tecnologia.model.capacidadtecnologia.gateways.CapacidadTecnologiaRepository;
import com.bootcamp.tecnologia.r2dbc.entity.CapacidadTecnologiaEntity;
import com.bootcamp.tecnologia.r2dbc.helper.ReactiveAdapterOperations;
import com.bootcamp.tecnologia.r2dbc.repository.CapacidadTecnologiaR2dbcRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Repository
public class CapacidadTecnologiaRepositoryAdapter extends ReactiveAdapterOperations<CapacidadTecnologia, CapacidadTecnologiaEntity, Long, CapacidadTecnologiaR2dbcRepository>
        implements CapacidadTecnologiaRepository {

    private final TransactionalOperator transactionalOperator;

    public CapacidadTecnologiaRepositoryAdapter(CapacidadTecnologiaR2dbcRepository repository, ObjectMapper mapper,
                                                TransactionalOperator transactionalOperator) {
        super(repository, mapper, entity -> mapper.map(entity, CapacidadTecnologia.class));
        this.transactionalOperator = transactionalOperator;
    }

    // En una transaccion: si falla un vinculo no queda ninguno guardado
    @Override
    public Mono<Void> saveAll(List<CapacidadTecnologia> vinculos) {
        return transactionalOperator.transactional(saveAllEntities(Flux.fromIterable(vinculos)).then());
    }
}
