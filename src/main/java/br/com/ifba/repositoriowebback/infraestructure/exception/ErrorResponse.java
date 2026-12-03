package br.com.ifba.repositoriowebback.infraestructure.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

/** Corpo padronizado de todas as respostas de erro da API. */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {

    private final LocalDateTime timestamp = LocalDateTime.now();
    private final int status;
    private final String message;
    private String path;
    /** Erros de validação por campo (apenas quando houver). */
    private Map<String, String> errors;
    /** Stacktrace (apenas quando app.error.print-stacktrace=true). */
    private String stacktrace;

    public ErrorResponse(final int status, final String message) {
        this.status = status;
        this.message = message;
    }
}
