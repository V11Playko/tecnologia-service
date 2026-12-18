package com.bootcamp.tecnologia.api.exceptionhandler;

import com.bootcamp.tecnologia.api.dto.response.ErrorResponseDto;
import com.bootcamp.tecnologia.model.exception.DescripcionMuyLargaException;
import com.bootcamp.tecnologia.model.exception.DescripcionObligatoriaException;
import com.bootcamp.tecnologia.model.exception.NombreMuyLargoException;
import com.bootcamp.tecnologia.model.exception.NombreObligatorioException;
import com.bootcamp.tecnologia.model.exception.TecnologiaYaExisteException;
import org.springframework.core.annotation.Order;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.codec.HttpMessageWriter;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.HandlerStrategies;
import org.springframework.web.reactive.function.server.ServerResponse;
import org.springframework.web.reactive.result.view.ViewResolver;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebExceptionHandler;
import reactor.core.publisher.Mono;

import java.util.List;

import static com.bootcamp.tecnologia.api.config.Constants.CUERPO_INVALIDO_MESSAGE;
import static com.bootcamp.tecnologia.api.config.Constants.DESCRIPCION_MUY_LARGA_MESSAGE;
import static com.bootcamp.tecnologia.api.config.Constants.DESCRIPCION_OBLIGATORIA_MESSAGE;
import static com.bootcamp.tecnologia.api.config.Constants.ERROR_INTERNO_MESSAGE;
import static com.bootcamp.tecnologia.api.config.Constants.NOMBRE_MUY_LARGO_MESSAGE;
import static com.bootcamp.tecnologia.api.config.Constants.NOMBRE_OBLIGATORIO_MESSAGE;
import static com.bootcamp.tecnologia.api.config.Constants.TECNOLOGIA_YA_EXISTE_MESSAGE;

@Component
@Order(-2)
public class GlobalExceptionHandler implements WebExceptionHandler {

    @Override
    public Mono<Void> handle(ServerWebExchange exchange, Throwable error) {
        ErrorResponseDto body = construir(error);
        return ServerResponse.status(body.getStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(body)
                .flatMap(response -> response.writeTo(exchange, new ServerResponse.Context() {
                    @Override
                    public List<HttpMessageWriter<?>> messageWriters() {
                        return HandlerStrategies.withDefaults().messageWriters();
                    }

                    @Override
                    public List<ViewResolver> viewResolvers() {
                        return List.of();
                    }
                }));
    }

    private ErrorResponseDto construir(Throwable error) {
        return switch (error) {
            case NombreObligatorioException e -> respuesta(HttpStatus.BAD_REQUEST, NOMBRE_OBLIGATORIO_MESSAGE);
            case NombreMuyLargoException e -> respuesta(HttpStatus.BAD_REQUEST, NOMBRE_MUY_LARGO_MESSAGE);
            case DescripcionObligatoriaException e -> respuesta(HttpStatus.BAD_REQUEST, DESCRIPCION_OBLIGATORIA_MESSAGE);
            case DescripcionMuyLargaException e -> respuesta(HttpStatus.BAD_REQUEST, DESCRIPCION_MUY_LARGA_MESSAGE);
            case TecnologiaYaExisteException e -> respuesta(HttpStatus.CONFLICT, TECNOLOGIA_YA_EXISTE_MESSAGE);
            case DuplicateKeyException e -> respuesta(HttpStatus.CONFLICT, TECNOLOGIA_YA_EXISTE_MESSAGE);
            case ResponseStatusException e when e.getStatusCode().is4xxClientError() ->
                    respuesta(HttpStatus.valueOf(e.getStatusCode().value()), CUERPO_INVALIDO_MESSAGE);
            default -> respuesta(HttpStatus.INTERNAL_SERVER_ERROR, ERROR_INTERNO_MESSAGE);
        };
    }

    private ErrorResponseDto respuesta(HttpStatus status, String message) {
        return new ErrorResponseDto(status.value(), message);
    }
}
