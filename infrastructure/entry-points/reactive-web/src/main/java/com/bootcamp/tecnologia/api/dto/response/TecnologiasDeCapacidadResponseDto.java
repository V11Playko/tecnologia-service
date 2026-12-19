package com.bootcamp.tecnologia.api.dto.response;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonPropertyOrder({"idCapacidad", "tecnologias"})
public class TecnologiasDeCapacidadResponseDto {
    private Long idCapacidad;
    private List<TecnologiaResumenResponseDto> tecnologias;
}
