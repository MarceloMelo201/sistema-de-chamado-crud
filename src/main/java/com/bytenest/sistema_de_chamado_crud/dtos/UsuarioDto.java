package com.bytenest.sistema_de_chamado_crud.dtos;

import com.bytenest.sistema_de_chamado_crud.enums.Cargo;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UsuarioDto(

        @NotBlank
        String nome,

        @Email
        String email,

        @NotNull
        Cargo cargo
) {
}
