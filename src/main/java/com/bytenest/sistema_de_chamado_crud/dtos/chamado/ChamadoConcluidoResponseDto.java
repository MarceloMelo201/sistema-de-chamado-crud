package com.bytenest.sistema_de_chamado_crud.dtos.chamado;

import com.bytenest.sistema_de_chamado_crud.enums.Prioridade;
import com.bytenest.sistema_de_chamado_crud.enums.Status;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ChamadoConcluidoResponseDto(
        String titulo,

        String descricao,

        String resolucao,

        Status status,

        Prioridade prioridade,

        @JsonFormat(pattern = "dd-MM-yyyy HH:mm:ss")
        LocalDateTime dataAbertura,

        @JsonFormat(pattern = "dd-MM-yyyy HH:mm:ss")
        LocalDateTime dataFechamento
) implements ChamadoResponseDto {
}
