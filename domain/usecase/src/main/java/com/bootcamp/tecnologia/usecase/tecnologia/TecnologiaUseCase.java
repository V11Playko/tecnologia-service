package com.bootcamp.tecnologia.usecase.tecnologia;

import com.bootcamp.tecnologia.model.exception.DescripcionMuyLargaException;
import com.bootcamp.tecnologia.model.exception.DescripcionObligatoriaException;
import com.bootcamp.tecnologia.model.exception.NombreMuyLargoException;
import com.bootcamp.tecnologia.model.exception.NombreObligatorioException;
import com.bootcamp.tecnologia.model.exception.TecnologiaYaExisteException;
import com.bootcamp.tecnologia.model.tecnologia.Tecnologia;
import com.bootcamp.tecnologia.model.tecnologia.gateways.TecnologiaRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@RequiredArgsConstructor
public class TecnologiaUseCase {

    private static final int MAX_NOMBRE = 50;
    private static final int MAX_DESCRIPCION = 90;

    private final TecnologiaRepository tecnologiaRepository;

    public Mono<Tecnologia> registrar(Tecnologia tecnologia) {
        return Mono.fromCallable(() -> validar(tecnologia))
                .flatMap(valida -> tecnologiaRepository.existsByNombre(valida.getNombre())
                        .flatMap(existe -> Boolean.TRUE.equals(existe)
                                ? Mono.error(new TecnologiaYaExisteException())
                                : tecnologiaRepository.save(valida)));
    }

    public Flux<Long> consultarExistentes(List<Long> ids) {
        return tecnologiaRepository.findIdsExistentes(ids);
    }

    private Tecnologia validar(Tecnologia tecnologia) {
        String nombre = tecnologia.getNombre() == null ? "" : tecnologia.getNombre().trim();
        String descripcion = tecnologia.getDescripcion() == null ? "" : tecnologia.getDescripcion().trim();

        if (nombre.isEmpty()) {
            throw new NombreObligatorioException();
        }
        if (nombre.length() > MAX_NOMBRE) {
            throw new NombreMuyLargoException();
        }
        if (descripcion.isEmpty()) {
            throw new DescripcionObligatoriaException();
        }
        if (descripcion.length() > MAX_DESCRIPCION) {
            throw new DescripcionMuyLargaException();
        }
        tecnologia.setNombre(nombre);
        tecnologia.setDescripcion(descripcion);
        return tecnologia;
    }
}
