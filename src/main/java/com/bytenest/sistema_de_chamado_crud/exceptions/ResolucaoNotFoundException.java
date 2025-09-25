package com.bytenest.sistema_de_chamado_crud.exceptions;

public class ResolucaoNotFoundException extends RuntimeException {
    public ResolucaoNotFoundException() {
        super("Resolução não encontrada.");
    }
}
