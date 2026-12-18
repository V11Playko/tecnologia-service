package com.bootcamp.tecnologia.model.tecnologia;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tecnologia {
    private Long id;
    private String nombre;
    private String descripcion;
}
