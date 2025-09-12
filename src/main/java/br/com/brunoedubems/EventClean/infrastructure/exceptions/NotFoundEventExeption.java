package br.com.brunoedubems.EventClean.infrastructure.exceptions;

public class NotFoundEventExeption extends RuntimeException {
    public NotFoundEventExeption(String message) {
        super(message);
    }
}
