package com.bytenest.sistema_de_chamado_crud.dtos.usuario;

import com.bytenest.sistema_de_chamado_crud.enums.Cargo;

public record UsuarioUpdateDto(

        String nome,
        String email,
        Cargo cargo
) {
}
