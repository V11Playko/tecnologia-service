package com.bootcamp.tecnologia.usecase.tecnologia;

import com.bootcamp.tecnologia.model.exception.DescripcionMuyLargaException;
import com.bootcamp.tecnologia.model.exception.DescripcionObligatoriaException;
import com.bootcamp.tecnologia.model.exception.NombreMuyLargoException;
import com.bootcamp.tecnologia.model.exception.NombreObligatorioException;
import com.bootcamp.tecnologia.model.exception.TecnologiaYaExisteException;
import com.bootcamp.tecnologia.model.tecnologia.Tecnologia;
import com.bootcamp.tecnologia.model.tecnologia.gateways.TecnologiaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TecnologiaUseCaseTest {

    @Mock
    private TecnologiaRepository tecnologiaRepository;

    @InjectMocks
    private TecnologiaUseCase tecnologiaUseCase;

    private Tecnologia tecnologia(String nombre, String descripcion) {
        Tecnologia tecnologia = new Tecnologia();
        tecnologia.setNombre(nombre);
        tecnologia.setDescripcion(descripcion);
        return tecnologia;
    }

    @Test
    void registrar_deberiaGuardar_cuandoLosDatosSonValidos() {
        Tecnologia tecnologia = tecnologia("Java", "Lenguaje orientado a objetos");
        when(tecnologiaRepository.existsByNombre("Java")).thenReturn(Mono.just(false));
        when(tecnologiaRepository.save(tecnologia)).thenReturn(Mono.just(tecnologia));

        StepVerifier.create(tecnologiaUseCase.registrar(tecnologia))
                .expectNext(tecnologia)
                .verifyComplete();

        verify(tecnologiaRepository).save(tecnologia);
    }

    @Test
    void registrar_deberiaQuitarLosEspacios_antesDeValidarYGuardar() {
        Tecnologia tecnologia = tecnologia("  Java  ", "  Lenguaje  ");
        when(tecnologiaRepository.existsByNombre("Java")).thenReturn(Mono.just(false));
        when(tecnologiaRepository.save(tecnologia)).thenReturn(Mono.just(tecnologia));

        StepVerifier.create(tecnologiaUseCase.registrar(tecnologia))
                .expectNextMatches(guardada -> "Java".equals(guardada.getNombre())
                        && "Lenguaje".equals(guardada.getDescripcion()))
                .verifyComplete();
    }

    @Test
    void registrar_deberiaAceptarElLimite_cuandoNombreTiene50YDescripcionTiene90() {
        Tecnologia tecnologia = tecnologia("n".repeat(50), "d".repeat(90));
        when(tecnologiaRepository.existsByNombre("n".repeat(50))).thenReturn(Mono.just(false));
        when(tecnologiaRepository.save(tecnologia)).thenReturn(Mono.just(tecnologia));

        StepVerifier.create(tecnologiaUseCase.registrar(tecnologia))
                .expectNext(tecnologia)
                .verifyComplete();
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void registrar_deberiaFallar_cuandoElNombreEstaVacio(String nombre) {
        Tecnologia tecnologia = tecnologia(nombre, "Con descripcion");

        StepVerifier.create(tecnologiaUseCase.registrar(tecnologia))
                .expectError(NombreObligatorioException.class)
                .verify();

        verify(tecnologiaRepository, never()).save(any());
    }

    @Test
    void registrar_deberiaFallar_cuandoElNombreTiene51Caracteres() {
        Tecnologia tecnologia = tecnologia("n".repeat(51), "Con descripcion");

        StepVerifier.create(tecnologiaUseCase.registrar(tecnologia))
                .expectError(NombreMuyLargoException.class)
                .verify();

        verify(tecnologiaRepository, never()).save(any());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void registrar_deberiaFallar_cuandoLaDescripcionEstaVacia(String descripcion) {
        Tecnologia tecnologia = tecnologia("Java", descripcion);

        StepVerifier.create(tecnologiaUseCase.registrar(tecnologia))
                .expectError(DescripcionObligatoriaException.class)
                .verify();

        verify(tecnologiaRepository, never()).save(any());
    }

    @Test
    void registrar_deberiaFallar_cuandoLaDescripcionTiene91Caracteres() {
        Tecnologia tecnologia = tecnologia("Java", "d".repeat(91));

        StepVerifier.create(tecnologiaUseCase.registrar(tecnologia))
                .expectError(DescripcionMuyLargaException.class)
                .verify();

        verify(tecnologiaRepository, never()).save(any());
    }

    @Test
    void registrar_deberiaFallar_cuandoElNombreYaExiste() {
        Tecnologia tecnologia = tecnologia("Java", "Lenguaje orientado a objetos");
        when(tecnologiaRepository.existsByNombre("Java")).thenReturn(Mono.just(true));

        StepVerifier.create(tecnologiaUseCase.registrar(tecnologia))
                .expectError(TecnologiaYaExisteException.class)
                .verify();

        verify(tecnologiaRepository, never()).save(any());
    }

    @Test
    void consultarExistentes_deberiaDevolverSoloLosIdsQueExisten() {
        when(tecnologiaRepository.findIdsExistentes(List.of(1L, 2L, 99L))).thenReturn(Flux.just(1L, 2L));

        StepVerifier.create(tecnologiaUseCase.consultarExistentes(List.of(1L, 2L, 99L)))
                .expectNext(1L, 2L)
                .verifyComplete();
    }
}
