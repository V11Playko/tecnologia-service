package com.bootcamp.tecnologia.model.capacidadtecnologia;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Vinculo entre una capacidad (otro servicio) y una tecnologia
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CapacidadTecnologia {
    private Long id;
    private Long idCapacidad;
    private Long idTecnologia;
}
