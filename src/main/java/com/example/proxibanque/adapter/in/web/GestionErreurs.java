package com.example.proxibanque.adapter.in.web;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GestionErreurs {

    @ExceptionHandler
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> refuser(Exception e) throws Exception {
        if (e.getClass() != Exception.class) {
            throw e;
        }
        return Map.of("message", e.getMessage());
    }
}
