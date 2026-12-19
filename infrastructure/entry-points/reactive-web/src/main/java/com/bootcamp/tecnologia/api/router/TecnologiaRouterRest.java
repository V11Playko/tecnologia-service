package com.bootcamp.tecnologia.api.router;

import com.bootcamp.tecnologia.api.dto.request.TecnologiaRequestDto;
import com.bootcamp.tecnologia.api.dto.response.ErrorResponseDto;
import com.bootcamp.tecnologia.api.handler.TecnologiaHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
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

import static com.bootcamp.tecnologia.api.config.Constants.TECNOLOGIAS_EXISTENTES_PATH;
import static com.bootcamp.tecnologia.api.config.Constants.TECNOLOGIAS_PATH;
import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class TecnologiaRouterRest {

    @RouterOperations({
            @RouterOperation(
                    path = TECNOLOGIAS_PATH,
                    method = RequestMethod.POST,
                    beanClass = TecnologiaHandler.class,
                    beanMethod = "registrarTecnologia",
                    operation = @Operation(
                            operationId = "registrarTecnologia",
                            summary = "Registrar una tecnologia",
                            requestBody = @RequestBody(required = true,
                                    content = @Content(schema = @Schema(implementation = TecnologiaRequestDto.class))),
                            responses = {
                                    @ApiResponse(responseCode = "201", description = "Tecnologia creada"),
                                    @ApiResponse(responseCode = "400", description = "Datos invalidos",
                                            content = @Content(schema = @Schema(implementation = ErrorResponseDto.class))),
                                    @ApiResponse(responseCode = "409", description = "El nombre ya existe",
                                            content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
                            })),
            @RouterOperation(
                    path = TECNOLOGIAS_EXISTENTES_PATH,
                    method = RequestMethod.GET,
                    beanClass = TecnologiaHandler.class,
                    beanMethod = "consultarTecnologiasExistentes",
                    operation = @Operation(
                            operationId = "consultarTecnologiasExistentes",
                            summary = "Consultar cuales de los ids existen",
                            parameters = @Parameter(name = "ids", in = ParameterIn.QUERY, required = true,
                                    description = "Ids separados por coma", example = "1,2,3"),
                            responses = {
                                    @ApiResponse(responseCode = "200", description = "Ids que existen, por ejemplo [1,2]"),
                                    @ApiResponse(responseCode = "400", description = "Parametro ids invalido",
                                            content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
                            }))
    })
    @Bean
    public RouterFunction<ServerResponse> routerFunction(TecnologiaHandler tecnologiaHandler) {
        return route(POST(TECNOLOGIAS_PATH), tecnologiaHandler::registrarTecnologia)
                .andRoute(GET(TECNOLOGIAS_EXISTENTES_PATH), tecnologiaHandler::consultarTecnologiasExistentes);
    }
}
