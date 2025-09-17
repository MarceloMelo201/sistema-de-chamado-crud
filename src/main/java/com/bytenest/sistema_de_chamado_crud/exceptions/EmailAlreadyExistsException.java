package com.bytenest.sistema_de_chamado_crud.exceptions;

public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException() {
        super("Email já cadastrado.");
    }
}
