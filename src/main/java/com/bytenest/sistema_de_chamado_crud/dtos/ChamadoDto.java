package com.bytenest.sistema_de_chamado_crud.dtos;

import com.bytenest.sistema_de_chamado_crud.entities.Usuario;
import com.bytenest.sistema_de_chamado_crud.enums.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ChamadoDto(

        @NotBlank
        String titulo,

        @NotBlank
        String descricao,

        @NotNull
        Status status,

        @NotNull
        Usuario usuario
) {
}
