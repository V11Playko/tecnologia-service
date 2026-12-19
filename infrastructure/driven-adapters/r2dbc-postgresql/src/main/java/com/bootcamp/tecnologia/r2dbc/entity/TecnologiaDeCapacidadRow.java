package com.bootcamp.tecnologia.r2dbc.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TecnologiaDeCapacidadRow {
    private Long idCapacidad;
    private Long idTecnologia;
    private String nombre;
}
