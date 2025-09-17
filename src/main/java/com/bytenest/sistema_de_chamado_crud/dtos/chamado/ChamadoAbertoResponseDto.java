package com.bytenest.sistema_de_chamado_crud.dtos.chamado;

import com.bytenest.sistema_de_chamado_crud.enums.Prioridade;
import com.bytenest.sistema_de_chamado_crud.enums.Status;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Builder
public record ChamadoAbertoResponseDto(

        String titulo,

        String descricao,

        Status status,

        Prioridade prioridade,

        @JsonFormat(pattern = "dd-MM-yyyy HH:mm:ss")
        LocalDateTime dataAbertura
) implements ChamadoResponseDto {
}
