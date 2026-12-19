package com.bootcamp.tecnologia.model.capacidadtecnologia.gateways;

import com.bootcamp.tecnologia.model.capacidadtecnologia.CapacidadTecnologia;
import com.bootcamp.tecnologia.model.capacidadtecnologia.Direccion;
import com.bootcamp.tecnologia.model.capacidadtecnologia.TecnologiasDeCapacidad;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface CapacidadTecnologiaRepository {
    // Guarda todos los vinculos o ninguno
    Mono<Void> saveAll(List<CapacidadTecnologia> vinculos);

    // Tecnologias (id y nombre) de cada capacidad pedida
    Flux<TecnologiasDeCapacidad> findTecnologiasByCapacidades(List<Long> idsCapacidad);

    // Una pagina de capacidades ordenada por cantidad de tecnologias, con sus tecnologias
    Flux<TecnologiasDeCapacidad> findPaginaOrdenadaPorCantidad(Direccion direccion, int page, int size);
}
