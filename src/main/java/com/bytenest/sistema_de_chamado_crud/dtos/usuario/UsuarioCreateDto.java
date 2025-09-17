package com.bytenest.sistema_de_chamado_crud.dtos.usuario;

import com.bytenest.sistema_de_chamado_crud.enums.Cargo;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UsuarioCreateDto(

        @NotBlank
        String nome,

        @Email
        String email,

        @NotNull
        Cargo cargo
) {
}
