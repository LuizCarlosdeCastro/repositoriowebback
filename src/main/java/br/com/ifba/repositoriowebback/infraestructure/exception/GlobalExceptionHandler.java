package br.com.ifba.repositoriowebback.infraestructure.exception;

import java.util.LinkedHashMap;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;

/** Tratamento centralizado e padronizado de exceções da API. */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /** Habilita o envio do stacktrace no corpo da resposta (use apenas em desenvolvimento). */
    @Value("${app.error.print-stacktrace:false}")
    private boolean printStackTrace;

    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<Object> handleBusinessException(final BusinessException businessException,
                                                          final WebRequest request) {
        final String mensagemErro = businessException.getMessage();
        log.error(mensagemErro, businessException);
        return construirMensagemDeErro(businessException, mensagemErro, HttpStatus.BAD_REQUEST, request);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<Object> handleResourceNotFoundException(final ResourceNotFoundException exception,
                                                                  final WebRequest request) {
        log.error(exception.getMessage(), exception);
        return construirMensagemDeErro(exception, exception.getMessage(), HttpStatus.NOT_FOUND, request);
    }

    @ExceptionHandler(UnauthorizedException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ResponseEntity<Object> handleUnauthorizedException(final UnauthorizedException exception,
                                                              final WebRequest request) {
        log.error(exception.getMessage(), exception);
        return construirMensagemDeErro(exception, exception.getMessage(), HttpStatus.UNAUTHORIZED, request);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<Object> handleValidationException(final MethodArgumentNotValidException exception,
                                                            final WebRequest request) {
        final Map<String, String> erros = new LinkedHashMap<>();
        exception.getBindingResult().getFieldErrors()
                .forEach(error -> erros.put(error.getField(), error.getDefaultMessage()));

        log.error("Erro de validação: {}", erros);

        final ErrorResponse errorResponse = criarErrorResponse(
                exception, "Erro de validação nos dados enviados", HttpStatus.BAD_REQUEST, request);
        errorResponse.setErrors(erros);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<Object> handleMessageNotReadable(final HttpMessageNotReadableException exception,
                                                           final WebRequest request) {
        log.error("Corpo da requisição inválido", exception);
        return construirMensagemDeErro(exception, "Corpo da requisição ausente ou malformado",
                HttpStatus.BAD_REQUEST, request);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Object> handleIntegridade(final DataIntegrityViolationException exception,
                                                    final WebRequest request) {
        return construirMensagemDeErro(exception, "Registro em uso ou duplicado", HttpStatus.CONFLICT, request);
    }

    /** Qualquer exceção não prevista vira um 500 sem vazar detalhes internos. */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<Object> handleGenericException(final Exception exception, final WebRequest request) {
        log.error("Erro interno não tratado", exception);
        return construirMensagemDeErro(exception, "Erro interno no servidor",
                HttpStatus.INTERNAL_SERVER_ERROR, request);
    }

    /** Constrói uma resposta de erro padronizada. */
    private ResponseEntity<Object> construirMensagemDeErro(final Exception exception,
                                                           final String message,
                                                           final HttpStatus httpStatus,
                                                           final WebRequest request) {
        final ErrorResponse errorResponse = criarErrorResponse(exception, message, httpStatus, request);
        return ResponseEntity.status(httpStatus).body(errorResponse);
    }

    private ErrorResponse criarErrorResponse(final Exception exception,
                                             final String message,
                                             final HttpStatus httpStatus,
                                             final WebRequest request) {
        final ErrorResponse errorResponse = new ErrorResponse(httpStatus.value(), message);
        if (request instanceof ServletWebRequest servletWebRequest) {
            errorResponse.setPath(servletWebRequest.getRequest().getRequestURI());
        }
        if (this.printStackTrace) {
            errorResponse.setStacktrace(ExceptionUtils.getStackTrace(exception));
        }
        return errorResponse;
    }
}
