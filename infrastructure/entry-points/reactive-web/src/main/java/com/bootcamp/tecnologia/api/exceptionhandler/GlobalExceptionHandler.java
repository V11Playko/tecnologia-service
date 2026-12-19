package com.bootcamp.tecnologia.api.exceptionhandler;

import com.bootcamp.tecnologia.api.dto.response.ErrorResponseDto;
import com.bootcamp.tecnologia.model.exception.CredencialesInvalidasException;
import com.bootcamp.tecnologia.model.exception.DescripcionMuyLargaException;
import com.bootcamp.tecnologia.model.exception.DescripcionObligatoriaException;
import com.bootcamp.tecnologia.model.exception.DireccionInvalidaException;
import com.bootcamp.tecnologia.model.exception.EmailInvalidoException;
import com.bootcamp.tecnologia.model.exception.EmailYaExisteException;
import com.bootcamp.tecnologia.model.exception.NombreMuyLargoException;
import com.bootcamp.tecnologia.model.exception.NombreObligatorioException;
import com.bootcamp.tecnologia.model.exception.NombreUsuarioObligatorioException;
import com.bootcamp.tecnologia.model.exception.PaginaInvalidaException;
import com.bootcamp.tecnologia.model.exception.PasswordInvalidaException;
import com.bootcamp.tecnologia.model.exception.TecnologiaYaExisteException;
import com.bootcamp.tecnologia.model.exception.TecnologiasRequeridasException;
import lombok.extern.slf4j.Slf4j;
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

import static com.bootcamp.tecnologia.api.config.Constants.DIRECCION_INVALIDA_MESSAGE;
import static com.bootcamp.tecnologia.api.config.Constants.PAGINA_INVALIDA_MESSAGE;
import static com.bootcamp.tecnologia.api.config.Constants.PETICION_INVALIDA_MESSAGE;
import static com.bootcamp.tecnologia.api.config.Constants.CREDENCIALES_INVALIDAS_MESSAGE;
import static com.bootcamp.tecnologia.api.config.Constants.EMAIL_INVALIDO_MESSAGE;
import static com.bootcamp.tecnologia.api.config.Constants.EMAIL_YA_EXISTE_MESSAGE;
import static com.bootcamp.tecnologia.api.config.Constants.NOMBRE_USUARIO_OBLIGATORIO_MESSAGE;
import static com.bootcamp.tecnologia.api.config.Constants.PASSWORD_INVALIDA_MESSAGE;
import static com.bootcamp.tecnologia.api.config.Constants.DESCRIPCION_MUY_LARGA_MESSAGE;
import static com.bootcamp.tecnologia.api.config.Constants.DESCRIPCION_OBLIGATORIA_MESSAGE;
import static com.bootcamp.tecnologia.api.config.Constants.ERROR_INTERNO_MESSAGE;
import static com.bootcamp.tecnologia.api.config.Constants.NOMBRE_MUY_LARGO_MESSAGE;
import static com.bootcamp.tecnologia.api.config.Constants.NOMBRE_OBLIGATORIO_MESSAGE;
import static com.bootcamp.tecnologia.api.config.Constants.TECNOLOGIAS_REQUERIDAS_MESSAGE;
import static com.bootcamp.tecnologia.api.config.Constants.TECNOLOGIA_YA_EXISTE_MESSAGE;

@Slf4j
@Component
@Order(-2)
public class GlobalExceptionHandler implements WebExceptionHandler {

    @Override
    public Mono<Void> handle(ServerWebExchange exchange, Throwable error) {
        ErrorResponseDto body = construir(exchange, error);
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

    private ErrorResponseDto construir(ServerWebExchange exchange, Throwable error) {
        return switch (error) {
            case NombreObligatorioException e -> respuesta(HttpStatus.BAD_REQUEST, NOMBRE_OBLIGATORIO_MESSAGE);
            case NombreMuyLargoException e -> respuesta(HttpStatus.BAD_REQUEST, NOMBRE_MUY_LARGO_MESSAGE);
            case DescripcionObligatoriaException e -> respuesta(HttpStatus.BAD_REQUEST, DESCRIPCION_OBLIGATORIA_MESSAGE);
            case DescripcionMuyLargaException e -> respuesta(HttpStatus.BAD_REQUEST, DESCRIPCION_MUY_LARGA_MESSAGE);
            case TecnologiaYaExisteException e -> respuesta(HttpStatus.CONFLICT, TECNOLOGIA_YA_EXISTE_MESSAGE);
            case TecnologiasRequeridasException e -> respuesta(HttpStatus.BAD_REQUEST, TECNOLOGIAS_REQUERIDAS_MESSAGE);
            case PaginaInvalidaException e -> respuesta(HttpStatus.BAD_REQUEST, PAGINA_INVALIDA_MESSAGE);
            case DireccionInvalidaException e -> respuesta(HttpStatus.BAD_REQUEST, DIRECCION_INVALIDA_MESSAGE);
            case NombreUsuarioObligatorioException e -> respuesta(HttpStatus.BAD_REQUEST, NOMBRE_USUARIO_OBLIGATORIO_MESSAGE);
            case EmailInvalidoException e -> respuesta(HttpStatus.BAD_REQUEST, EMAIL_INVALIDO_MESSAGE);
            case PasswordInvalidaException e -> respuesta(HttpStatus.BAD_REQUEST, PASSWORD_INVALIDA_MESSAGE);
            case EmailYaExisteException e -> respuesta(HttpStatus.CONFLICT, EMAIL_YA_EXISTE_MESSAGE);
            case CredencialesInvalidasException e -> respuesta(HttpStatus.UNAUTHORIZED, CREDENCIALES_INVALIDAS_MESSAGE);
            case DuplicateKeyException e -> respuesta(HttpStatus.CONFLICT, TECNOLOGIA_YA_EXISTE_MESSAGE);
            case ResponseStatusException e when e.getStatusCode().is4xxClientError() ->
                    respuesta(HttpStatus.valueOf(e.getStatusCode().value()), PETICION_INVALIDA_MESSAGE);
            default -> {
                log.error("Error no controlado en {} {}", exchange.getRequest().getMethod(),
                        exchange.getRequest().getURI().getPath(), error);
                yield respuesta(HttpStatus.INTERNAL_SERVER_ERROR, ERROR_INTERNO_MESSAGE + ": " + detalle(error));
            }
        };
    }

    private String detalle(Throwable error) {
        return error.getClass().getSimpleName() + " - " + error.getMessage();
    }

    private ErrorResponseDto respuesta(HttpStatus status, String message) {
        return new ErrorResponseDto(status.value(), message);
    }
}
