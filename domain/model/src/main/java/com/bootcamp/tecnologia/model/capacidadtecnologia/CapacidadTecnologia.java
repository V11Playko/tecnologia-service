package com.bootcamp.tecnologia.model.capacidadtecnologia;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
