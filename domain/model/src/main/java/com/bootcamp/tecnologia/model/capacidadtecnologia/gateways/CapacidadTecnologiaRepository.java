package com.bootcamp.tecnologia.model.capacidadtecnologia.gateways;

import com.bootcamp.tecnologia.model.capacidadtecnologia.CapacidadTecnologia;
import reactor.core.publisher.Mono;

import java.util.List;

public interface CapacidadTecnologiaRepository {
    // Guarda todos los vinculos o ninguno
    Mono<Void> saveAll(List<CapacidadTecnologia> vinculos);
}
