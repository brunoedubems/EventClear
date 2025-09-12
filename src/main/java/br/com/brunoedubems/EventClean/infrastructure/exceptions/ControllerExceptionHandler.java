package br.com.brunoedubems.EventClean.infrastructure.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(DuplicateEventException.class)
    public ResponseEntity<Map<String, String>> hasdleDuplicateEventExceptions(DuplicateEventException exception) {
        Map<String, String> response = new HashMap<>();
        response.put("Error:", exception.getMessage());
        response.put("Message:", "Please, insert a valid hashId for you event");
        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }
    @ExceptionHandler(NotFoundEventExeption.class)
    public ResponseEntity<Map<String, String>> hasdleNotFoundEventExceptions(NotFoundEventExeption exception) {
        Map<String, String> response = new HashMap<>();
        response.put("Error:", exception.getMessage());
        response.put("Message:", "The request event was not found, check the identifier again");
        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }
}
