package com.bootcamp.tecnologia.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CapacidadTecnologiaRequestDto {
    @Schema(description = "Ids de las tecnologias de la capacidad", example = "[1, 2, 3]")
    private List<Long> idsTecnologias;
}
