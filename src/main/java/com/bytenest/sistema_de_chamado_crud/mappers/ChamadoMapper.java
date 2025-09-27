package com.bytenest.sistema_de_chamado_crud.mappers;

import com.bytenest.sistema_de_chamado_crud.dtos.chamado.ChamadoAbertoResponseDto;
import com.bytenest.sistema_de_chamado_crud.dtos.chamado.ChamadoConcluidoResponseDto;
import com.bytenest.sistema_de_chamado_crud.dtos.chamado.ChamadoCreateDto;
import com.bytenest.sistema_de_chamado_crud.dtos.chamado.ChamadoResponseDto;
import com.bytenest.sistema_de_chamado_crud.entities.Chamado;
import com.bytenest.sistema_de_chamado_crud.enums.Status;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ChamadoMapper {

    public Chamado paraEntidadeCreate(ChamadoCreateDto dto) {
        Chamado chamado = Chamado
                .builder()
                .titulo(dto.titulo())
                .descricao(dto.descricao())
                .status(Status.ABERTO)
                .prioridade(dto.prioridade())
                .dataAbertura(LocalDateTime.now())
                .build();

        return chamado;
    }


    public ChamadoAbertoResponseDto paraResponseAberto(Chamado chamado) {

        ChamadoAbertoResponseDto dto = ChamadoAbertoResponseDto
                .builder()
                .titulo(chamado.getTitulo())
                .descricao(chamado.getDescricao())
                .status(chamado.getStatus())
                .prioridade(chamado.getPrioridade())
                .dataAbertura(chamado.getDataAbertura())
                .build();

        return dto;
    }

    public ChamadoConcluidoResponseDto paraResponseConcluido(Chamado chamado) {
        ChamadoConcluidoResponseDto dto = ChamadoConcluidoResponseDto
                .builder()
                .titulo(chamado.getTitulo())
                .descricao(chamado.getDescricao())
                .resolucao(chamado.getResolucao())
                .status(chamado.getStatus())
                .prioridade(chamado.getPrioridade())
                .dataAbertura(chamado.getDataAbertura())
                .dataFechamento(chamado.getDataFechamento())
                .build();

        return dto;
    }

    public ChamadoResponseDto paraResponseAbertoOuFechado(Chamado chamado) {

        if (Status.ABERTO.equals(chamado.getStatus()) || Status.EM_ANDAMENTO.equals(chamado.getStatus())) {
            ChamadoAbertoResponseDto dto = ChamadoAbertoResponseDto
                    .builder()
                    .titulo(chamado.getTitulo())
                    .descricao(chamado.getDescricao())
                    .status(chamado.getStatus())
                    .prioridade(chamado.getPrioridade())
                    .dataAbertura(chamado.getDataAbertura())
                    .build();
            return dto;

        } else if (Status.FECHADO.equals(chamado.getStatus())) {
            ChamadoConcluidoResponseDto dto = ChamadoConcluidoResponseDto
                    .builder()
                    .titulo(chamado.getTitulo())
                    .descricao(chamado.getDescricao())
                    .resolucao(chamado.getResolucao())
                    .status(chamado.getStatus())
                    .prioridade(chamado.getPrioridade())
                    .dataAbertura(chamado.getDataAbertura())
                    .dataFechamento(chamado.getDataFechamento())
                    .build();

            return dto;
        }

        throw new IllegalArgumentException(STR."Status do chamado desconhecido: .\{chamado.getStatus()}");
    }


}
