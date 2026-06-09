package com.isaque.primeiro_spring.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(FilmeNaoEncontradoException.class)
        public String tratarFilmeNaoEncontrado(FilmeNaoEncontradoException ex) {
            return ex.getMessage();
    }
}
