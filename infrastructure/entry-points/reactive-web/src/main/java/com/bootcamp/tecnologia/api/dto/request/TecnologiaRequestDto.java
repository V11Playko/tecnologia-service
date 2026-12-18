package com.bootcamp.tecnologia.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TecnologiaRequestDto {
    @Schema(example = "Java", maxLength = 50)
    private String nombre;
    @Schema(example = "Lenguaje orientado a objetos", maxLength = 90)
    private String descripcion;
}
