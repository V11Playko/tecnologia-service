package com.bootcamp.tecnologia.usecase.capacidadtecnologia;

import com.bootcamp.tecnologia.model.capacidadtecnologia.CapacidadTecnologia;
import com.bootcamp.tecnologia.model.capacidadtecnologia.Direccion;
import com.bootcamp.tecnologia.model.capacidadtecnologia.TecnologiasDeCapacidad;
import com.bootcamp.tecnologia.model.capacidadtecnologia.gateways.CapacidadTecnologiaRepository;
import com.bootcamp.tecnologia.model.exception.DireccionInvalidaException;
import com.bootcamp.tecnologia.model.exception.PaginaInvalidaException;
import com.bootcamp.tecnologia.model.exception.TecnologiasRequeridasException;
import com.bootcamp.tecnologia.model.tecnologia.Tecnologia;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CapacidadTecnologiaUseCaseTest {

    @Mock
    private CapacidadTecnologiaRepository capacidadTecnologiaRepository;

    @InjectMocks
    private CapacidadTecnologiaUseCase capacidadTecnologiaUseCase;

    @Captor
    private ArgumentCaptor<List<CapacidadTecnologia>> vinculosCaptor;

    @Test
    void asociar_deberiaGuardarUnVinculoPorTecnologia() {
        when(capacidadTecnologiaRepository.saveAll(any())).thenReturn(Mono.empty());

        StepVerifier.create(capacidadTecnologiaUseCase.asociar(10L, List.of(1L, 2L, 3L)))
                .verifyComplete();

        verify(capacidadTecnologiaRepository).saveAll(vinculosCaptor.capture());
        List<CapacidadTecnologia> vinculos = vinculosCaptor.getValue();
        assertEquals(3, vinculos.size());
        assertEquals(10L, vinculos.get(0).getIdCapacidad());
        assertEquals(List.of(1L, 2L, 3L), vinculos.stream().map(CapacidadTecnologia::getIdTecnologia).toList());
    }

    @Test
    void asociar_deberiaFallar_cuandoLaListaEstaVacia() {
        StepVerifier.create(capacidadTecnologiaUseCase.asociar(10L, List.of()))
                .expectError(TecnologiasRequeridasException.class)
                .verify();

        verify(capacidadTecnologiaRepository, never()).saveAll(any());
    }

    @Test
    void asociar_deberiaFallar_cuandoLaListaEsNula() {
        StepVerifier.create(capacidadTecnologiaUseCase.asociar(10L, null))
                .expectError(TecnologiasRequeridasException.class)
                .verify();
    }

    @Test
    void consultarPorCapacidades_deberiaDevolverLasTecnologiasDeCadaCapacidad() {
        TecnologiasDeCapacidad capacidad = new TecnologiasDeCapacidad(1L, List.of(new Tecnologia(1L, "Java", null)));
        when(capacidadTecnologiaRepository.findTecnologiasByCapacidades(List.of(1L, 2L))).thenReturn(Flux.just(capacidad));

        StepVerifier.create(capacidadTecnologiaUseCase.consultarPorCapacidades(List.of(1L, 2L)))
                .expectNext(capacidad)
                .verifyComplete();
    }

    @Test
    void consultarPorCapacidades_deberiaDevolverVacio_sinConsultarLaBd_cuandoNoHayIds() {
        StepVerifier.create(capacidadTecnologiaUseCase.consultarPorCapacidades(List.of()))
                .verifyComplete();
        StepVerifier.create(capacidadTecnologiaUseCase.consultarPorCapacidades(null))
                .verifyComplete();

        verify(capacidadTecnologiaRepository, never()).findTecnologiasByCapacidades(any());
    }

    @Test
    void consultarOrdenadasPorCantidad_deberiaPedirLaPaginaAlRepositorio() {
        TecnologiasDeCapacidad capacidad = new TecnologiasDeCapacidad(2L, List.of(new Tecnologia(1L, "Java", null)));
        when(capacidadTecnologiaRepository.findPaginaOrdenadaPorCantidad(Direccion.DESC, 1, 5)).thenReturn(Flux.just(capacidad));

        StepVerifier.create(capacidadTecnologiaUseCase.consultarOrdenadasPorCantidad(Direccion.DESC, 1, 5))
                .expectNext(capacidad)
                .verifyComplete();
    }

    @Test
    void consultarOrdenadasPorCantidad_deberiaFallar_cuandoLaPaginaOElTamanoNoSonValidos() {
        StepVerifier.create(capacidadTecnologiaUseCase.consultarOrdenadasPorCantidad(Direccion.ASC, -1, 5))
                .expectError(PaginaInvalidaException.class)
                .verify();
        StepVerifier.create(capacidadTecnologiaUseCase.consultarOrdenadasPorCantidad(Direccion.ASC, 0, 0))
                .expectError(PaginaInvalidaException.class)
                .verify();

        verify(capacidadTecnologiaRepository, never()).findPaginaOrdenadaPorCantidad(any(), anyInt(), anyInt());
    }

    @Test
    void direccion_deberiaFallarConUnValorDesconocido() {
        assertEquals(Direccion.DESC, Direccion.desde("DESC"));
        assertThrows(DireccionInvalidaException.class, () -> Direccion.desde("arriba"));
    }
}
