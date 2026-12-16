package br.com.ifba.repositoriowebback.infraestructure.exception;


public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}
