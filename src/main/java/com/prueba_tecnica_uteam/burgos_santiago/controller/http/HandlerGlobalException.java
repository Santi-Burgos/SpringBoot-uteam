package com.prueba_tecnica_uteam.burgos_santiago.controller.http;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.prueba_tecnica_uteam.burgos_santiago.exception.PersonNotFoundException;

import jakarta.validation.ValidationException;

@RestControllerAdvice
public class HandlerGlobalException{
  @ExceptionHandler(PersonNotFoundException.class)
  public ResponseEntity<String> handleNotFound(PersonNotFoundException ex){
    return ResponseEntity.status(HttpStatus.NOT_FOUND)
    .body(ex.getMessage());
  }

  @ExceptionHandler(ValidationException.class)
  public ResponseEntity<String> handleCantValidate(PersonNotFoundException ex){
    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
    .body(ex.getMessage());
  }

}
