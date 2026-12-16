package br.com.ifba.repositoriowebback.infraestructure.exception;


/** Lançada quando as credenciais são inválidas (HTTP 401). */
public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String message) {
        super(message);
    }
}
