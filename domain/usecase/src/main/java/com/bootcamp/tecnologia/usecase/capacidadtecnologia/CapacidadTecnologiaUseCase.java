package com.bootcamp.tecnologia.usecase.capacidadtecnologia;

import com.bootcamp.tecnologia.model.capacidadtecnologia.CapacidadTecnologia;
import com.bootcamp.tecnologia.model.capacidadtecnologia.gateways.CapacidadTecnologiaRepository;
import com.bootcamp.tecnologia.model.exception.TecnologiasRequeridasException;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.List;

@RequiredArgsConstructor
public class CapacidadTecnologiaUseCase {

    private final CapacidadTecnologiaRepository capacidadTecnologiaRepository;

    // HU02: guarda los vinculos de una capacidad con sus tecnologias
    public Mono<Void> asociar(Long idCapacidad, List<Long> idsTecnologias) {
        if (idsTecnologias == null || idsTecnologias.isEmpty()) {
            return Mono.error(new TecnologiasRequeridasException());
        }
        List<CapacidadTecnologia> vinculos = idsTecnologias.stream()
                .map(idTecnologia -> CapacidadTecnologia.builder()
                        .idCapacidad(idCapacidad)
                        .idTecnologia(idTecnologia)
                        .build())
                .toList();
        return capacidadTecnologiaRepository.saveAll(vinculos);
    }
}
