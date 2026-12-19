package com.bootcamp.tecnologia.usecase.capacidadtecnologia;

import com.bootcamp.tecnologia.model.capacidadtecnologia.CapacidadTecnologia;
import com.bootcamp.tecnologia.model.capacidadtecnologia.gateways.CapacidadTecnologiaRepository;
import com.bootcamp.tecnologia.model.exception.TecnologiasRequeridasException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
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
}
