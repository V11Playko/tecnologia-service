package com.bootcamp.tecnologia.api.router;

import com.bootcamp.tecnologia.api.dto.request.CapacidadTecnologiaRequestDto;
import com.bootcamp.tecnologia.api.dto.response.ErrorResponseDto;
import com.bootcamp.tecnologia.api.dto.response.TecnologiasDeCapacidadResponseDto;
import com.bootcamp.tecnologia.api.handler.CapacidadTecnologiaHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.ArraySchema;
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

import static com.bootcamp.tecnologia.api.config.Constants.CAPACIDADES_TECNOLOGIAS_ORDENADAS_PATH;
import static com.bootcamp.tecnologia.api.config.Constants.CAPACIDADES_TECNOLOGIAS_PATH;
import static com.bootcamp.tecnologia.api.config.Constants.CAPACIDAD_TECNOLOGIAS_PATH;
import static org.springframework.web.reactive.function.server.RequestPredicates.DELETE;
import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class CapacidadTecnologiaRouterRest {

    @RouterOperations({
            @RouterOperation(
                    path = CAPACIDAD_TECNOLOGIAS_PATH,
                    method = RequestMethod.POST,
                    beanClass = CapacidadTecnologiaHandler.class,
                    beanMethod = "asociarTecnologias",
                    operation = @Operation(
                            operationId = "asociarTecnologias",
                            summary = "Guardar las tecnologias de una capacidad",
                            parameters = @Parameter(name = "idCapacidad", in = ParameterIn.PATH, required = true),
                            requestBody = @RequestBody(required = true,
                                    content = @Content(schema = @Schema(implementation = CapacidadTecnologiaRequestDto.class))),
                            responses = {
                                    @ApiResponse(responseCode = "201", description = "Vinculos guardados"),
                                    @ApiResponse(responseCode = "400", description = "Datos invalidos",
                                            content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
                            })),
            @RouterOperation(
                    path = CAPACIDADES_TECNOLOGIAS_PATH,
                    method = RequestMethod.GET,
                    beanClass = CapacidadTecnologiaHandler.class,
                    beanMethod = "consultarTecnologiasPorCapacidades",
                    operation = @Operation(
                            operationId = "consultarTecnologiasPorCapacidades",
                            summary = "Tecnologias (id y nombre) de varias capacidades",
                            parameters = @Parameter(name = "idsCapacidad", in = ParameterIn.QUERY, description = "Ids separados por coma", example = "1,2,3"),
                            responses = {
                                    @ApiResponse(responseCode = "200", description = "Tecnologias por capacidad",
                                            content = @Content(array = @ArraySchema(schema = @Schema(implementation = TecnologiasDeCapacidadResponseDto.class)))),
                                    @ApiResponse(responseCode = "400", description = "Ids invalidos",
                                            content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
                            })),
            @RouterOperation(
                    path = CAPACIDADES_TECNOLOGIAS_ORDENADAS_PATH,
                    method = RequestMethod.GET,
                    beanClass = CapacidadTecnologiaHandler.class,
                    beanMethod = "consultarCapacidadesOrdenadasPorCantidad",
                    operation = @Operation(
                            operationId = "consultarCapacidadesOrdenadasPorCantidad",
                            summary = "Pagina de capacidades ordenada por cantidad de tecnologias",
                            parameters = {
                                    @Parameter(name = "direction", in = ParameterIn.QUERY, description = "asc o desc", example = "asc"),
                                    @Parameter(name = "page", in = ParameterIn.QUERY, description = "Pagina, desde 0", example = "0"),
                                    @Parameter(name = "size", in = ParameterIn.QUERY, description = "Elementos por pagina", example = "10")
                            },
                            responses = {
                                    @ApiResponse(responseCode = "200", description = "Capacidades con sus tecnologias en orden",
                                            content = @Content(array = @ArraySchema(schema = @Schema(implementation = TecnologiasDeCapacidadResponseDto.class)))),
                                    @ApiResponse(responseCode = "400", description = "Parametros invalidos",
                                            content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
                            })),
            @RouterOperation(
                    path = CAPACIDADES_TECNOLOGIAS_PATH,
                    method = RequestMethod.DELETE,
                    beanClass = CapacidadTecnologiaHandler.class,
                    beanMethod = "liberarTecnologias",
                    operation = @Operation(
                            operationId = "liberarTecnologias",
                            summary = "Quitar las tecnologias de capacidades borradas y eliminar las que quedan sin uso",
                            parameters = @Parameter(name = "idsCapacidad", in = ParameterIn.QUERY, description = "Ids separados por coma", example = "1,2"),
                            responses = {
                                    @ApiResponse(responseCode = "204", description = "Tecnologias liberadas"),
                                    @ApiResponse(responseCode = "400", description = "Ids invalidos",
                                            content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
                            }))
    })
    @Bean
    public RouterFunction<ServerResponse> capacidadTecnologiaRouterFunction(CapacidadTecnologiaHandler capacidadTecnologiaHandler) {
        return route(POST(CAPACIDAD_TECNOLOGIAS_PATH), capacidadTecnologiaHandler::asociarTecnologias)
                .andRoute(GET(CAPACIDADES_TECNOLOGIAS_ORDENADAS_PATH), capacidadTecnologiaHandler::consultarCapacidadesOrdenadasPorCantidad)
                .andRoute(GET(CAPACIDADES_TECNOLOGIAS_PATH), capacidadTecnologiaHandler::consultarTecnologiasPorCapacidades)
                .andRoute(DELETE(CAPACIDADES_TECNOLOGIAS_PATH), capacidadTecnologiaHandler::liberarTecnologias);
    }
}
