package com.bytenest.sistema_de_chamado_crud.dtos.usuario;

import com.bytenest.sistema_de_chamado_crud.enums.Cargo;
import jakarta.validation.constraints.NotNull;

public record UsuarioResponseDto(

        String nome,

        @NotNull
        Cargo cargo
) {
}
