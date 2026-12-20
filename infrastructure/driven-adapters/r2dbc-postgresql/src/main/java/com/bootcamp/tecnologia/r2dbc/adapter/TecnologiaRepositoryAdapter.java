package com.bootcamp.tecnologia.r2dbc.adapter;

import com.bootcamp.tecnologia.model.tecnologia.Tecnologia;
import com.bootcamp.tecnologia.model.tecnologia.gateways.TecnologiaRepository;
import com.bootcamp.tecnologia.r2dbc.entity.TecnologiaEntity;
import com.bootcamp.tecnologia.r2dbc.helper.ReactiveAdapterOperations;
import com.bootcamp.tecnologia.r2dbc.repository.TecnologiaR2dbcRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Repository
public class TecnologiaRepositoryAdapter extends ReactiveAdapterOperations<Tecnologia, TecnologiaEntity, Long, TecnologiaR2dbcRepository>
        implements TecnologiaRepository {

    public TecnologiaRepositoryAdapter(TecnologiaR2dbcRepository repository, ObjectMapper mapper) {
        super(repository, mapper, entity -> mapper.map(entity, Tecnologia.class));
    }

    @Override
    public Mono<Boolean> existsByNombre(String nombre) {
        return repository.existsByNombreIgnoreCase(nombre);
    }

    @Override
    public Flux<Long> findIdsExistentes(List<Long> ids) {
        return repository.findAllById(ids).map(TecnologiaEntity::getId);
    }

    @Override
    public Mono<Void> deleteSinUso(List<Long> ids) {
        return repository.deleteSinUso(ids).then();
    }
}
