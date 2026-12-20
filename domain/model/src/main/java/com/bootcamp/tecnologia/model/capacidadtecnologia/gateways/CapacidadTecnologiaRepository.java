package com.bootcamp.tecnologia.model.capacidadtecnologia.gateways;

import com.bootcamp.tecnologia.model.capacidadtecnologia.CapacidadTecnologia;
import com.bootcamp.tecnologia.model.capacidadtecnologia.Direccion;
import com.bootcamp.tecnologia.model.capacidadtecnologia.TecnologiasDeCapacidad;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface CapacidadTecnologiaRepository {
    Mono<Void> saveAll(List<CapacidadTecnologia> vinculos);

    Flux<TecnologiasDeCapacidad> findTecnologiasByCapacidades(List<Long> idsCapacidad);

    Flux<TecnologiasDeCapacidad> findPaginaOrdenadaPorCantidad(Direccion direccion, int page, int size);

    // Ids de las tecnologias vinculadas a las capacidades pedidas
    Flux<Long> findIdsTecnologiaByCapacidades(List<Long> idsCapacidad);

    // Borra los vinculos de las capacidades pedidas
    Mono<Void> deleteByCapacidades(List<Long> idsCapacidad);
}
