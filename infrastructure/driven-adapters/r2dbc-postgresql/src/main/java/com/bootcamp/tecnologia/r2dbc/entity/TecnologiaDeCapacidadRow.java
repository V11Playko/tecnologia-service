package com.bootcamp.tecnologia.r2dbc.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Fila del join entre capacidad_tecnologias y tecnologias
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TecnologiaDeCapacidadRow {
    private Long idCapacidad;
    private Long idTecnologia;
    private String nombre;
}
