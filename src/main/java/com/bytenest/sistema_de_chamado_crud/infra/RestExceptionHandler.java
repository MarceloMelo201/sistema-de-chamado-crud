package com.bytenest.sistema_de_chamado_crud.infra;

import com.bytenest.sistema_de_chamado_crud.exceptions.ChamadoNotFoundException;
import com.bytenest.sistema_de_chamado_crud.exceptions.EmailAlreadyExistsException;
import com.bytenest.sistema_de_chamado_crud.exceptions.UsuarioNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;

import static org.hibernate.internal.util.collections.CollectionHelper.listOf;

@ControllerAdvice
public class RestExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler({
            UsuarioNotFoundException.class,
            ChamadoNotFoundException.class}
    )
    private ResponseEntity<RestApiError> notFoundHandler(RuntimeException exception){

        RestApiError restApiError = RestApiError.builder()
                .timeStamp(LocalDateTime.now())
                .codigo(HttpStatus.NOT_FOUND.value())
                .status(HttpStatus.NOT_FOUND)
                .erros(listOf(exception.getMessage()))
                .build();
        return new ResponseEntity<>(restApiError, HttpStatus.NOT_FOUND);
    }


    @ExceptionHandler(EmailAlreadyExistsException.class
    )
    private ResponseEntity<RestApiError> emailAlreadyExistsHandler(RuntimeException exception){
        RestApiError restApiError = RestApiError.builder()
                .timeStamp(LocalDateTime.now())
                .codigo(HttpStatus.CONFLICT.value())
                .status(HttpStatus.CONFLICT)
                .erros(listOf(exception.getMessage()))
                .build();
        return new ResponseEntity<>(restApiError, HttpStatus.CONFLICT);
    }
}
