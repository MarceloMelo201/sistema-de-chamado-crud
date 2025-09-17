package com.bytenest.sistema_de_chamado_crud.exceptions;

public class ChamadoNotFoundException extends RuntimeException {
    public ChamadoNotFoundException() {
        super("Chamado não encontrado.");
    }
}
