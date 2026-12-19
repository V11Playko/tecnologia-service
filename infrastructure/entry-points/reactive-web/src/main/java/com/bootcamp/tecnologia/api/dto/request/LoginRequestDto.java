package com.bootcamp.tecnologia.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestDto {
    @Schema(example = "ana@correo.com")
    private String email;
    @Schema(example = "Clave12345")
    private String password;
}
