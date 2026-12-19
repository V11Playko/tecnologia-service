package com.bootcamp.tecnologia.config;

import com.bootcamp.tecnologia.usecase.auth.AuthUseCase;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class AdminInicialConfig {

    @Bean
    public ApplicationRunner crearAdminInicial(AuthUseCase authUseCase,
                                               @Value("${admin.nombre}") String nombre,
                                               @Value("${admin.email}") String email,
                                               @Value("${admin.password}") String password) {
        return args -> {
            if (email.isBlank() || password.isBlank()) {
                log.warn("ADMIN_EMAIL o ADMIN_PASSWORD sin definir: no se crea el administrador inicial");
                return;
            }
            authUseCase.crearAdminSiNoExiste(nombre, email, password)
                    .doOnError(error -> log.error("No se pudo crear el administrador inicial", error))
                    .onErrorResume(error -> reactor.core.publisher.Mono.empty())
                    .block();
        };
    }
}
