package com.bytenest.sistema_de_chamado_crud.exceptions;


public class UsuarioNotFoundException extends RuntimeException {

    public UsuarioNotFoundException() {
        super("Usuário não encontrado.");
    }

}
