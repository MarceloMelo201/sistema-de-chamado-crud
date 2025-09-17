package com.bytenest.sistema_de_chamado_crud.dtos.chamado;

import com.bytenest.sistema_de_chamado_crud.enums.Prioridade;
import com.bytenest.sistema_de_chamado_crud.enums.Status;

public record ChamadoUpdateDto(

        String titulo,

        String descricao,

        String resolucao,

        Status status,

        Prioridade prioridade

) {
}
