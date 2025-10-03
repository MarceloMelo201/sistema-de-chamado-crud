package com.bytenest.sistema_de_chamado_crud.dtos.chamado;

import com.bytenest.sistema_de_chamado_crud.entities.Usuario;
import com.bytenest.sistema_de_chamado_crud.enums.Prioridade;
import com.bytenest.sistema_de_chamado_crud.enums.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ChamadoCreateDto(

        @NotBlank
        String titulo,

        @NotBlank
        String descricao,

        @NotNull
        Prioridade prioridade,

        @NotNull
        UUID usuarioId
) {}
