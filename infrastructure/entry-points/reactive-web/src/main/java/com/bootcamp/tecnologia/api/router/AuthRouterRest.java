package com.bootcamp.tecnologia.api.router;

import com.bootcamp.tecnologia.api.dto.request.LoginRequestDto;
import com.bootcamp.tecnologia.api.dto.request.RegistroRequestDto;
import com.bootcamp.tecnologia.api.dto.response.ErrorResponseDto;
import com.bootcamp.tecnologia.api.dto.response.TokenResponseDto;
import com.bootcamp.tecnologia.api.handler.AuthHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static com.bootcamp.tecnologia.api.config.Constants.AUTH_LOGIN_PATH;
import static com.bootcamp.tecnologia.api.config.Constants.AUTH_REGISTRO_PATH;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class AuthRouterRest {

    @RouterOperations({
            @RouterOperation(
                    path = AUTH_REGISTRO_PATH,
                    method = RequestMethod.POST,
                    beanClass = AuthHandler.class,
                    beanMethod = "registrar",
                    operation = @Operation(
                            operationId = "registrarUsuario",
                            summary = "Registrar un usuario con rol PERSONA",
                            requestBody = @RequestBody(required = true,
                                    content = @Content(schema = @Schema(implementation = RegistroRequestDto.class))),
                            responses = {
                                    @ApiResponse(responseCode = "201", description = "Usuario creado"),
                                    @ApiResponse(responseCode = "400", description = "Datos invalidos",
                                            content = @Content(schema = @Schema(implementation = ErrorResponseDto.class))),
                                    @ApiResponse(responseCode = "409", description = "El email ya esta registrado",
                                            content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
                            })),
            @RouterOperation(
                    path = AUTH_LOGIN_PATH,
                    method = RequestMethod.POST,
                    beanClass = AuthHandler.class,
                    beanMethod = "login",
                    operation = @Operation(
                            operationId = "login",
                            summary = "Iniciar sesion y obtener el token JWT",
                            requestBody = @RequestBody(required = true,
                                    content = @Content(schema = @Schema(implementation = LoginRequestDto.class))),
                            responses = {
                                    @ApiResponse(responseCode = "200", description = "Token generado",
                                            content = @Content(schema = @Schema(implementation = TokenResponseDto.class))),
                                    @ApiResponse(responseCode = "401", description = "Credenciales invalidas",
                                            content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
                            }))
    })
    @Bean
    public RouterFunction<ServerResponse> authRouterFunction(AuthHandler authHandler) {
        return route(POST(AUTH_REGISTRO_PATH), authHandler::registrar)
                .andRoute(POST(AUTH_LOGIN_PATH), authHandler::login);
    }
}
