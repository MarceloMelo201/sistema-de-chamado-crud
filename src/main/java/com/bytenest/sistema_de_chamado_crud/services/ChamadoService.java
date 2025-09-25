package com.bytenest.sistema_de_chamado_crud.services;

import com.bytenest.sistema_de_chamado_crud.dtos.chamado.*;
import com.bytenest.sistema_de_chamado_crud.entities.Chamado;
import com.bytenest.sistema_de_chamado_crud.enums.Status;
import com.bytenest.sistema_de_chamado_crud.exceptions.ChamadoNotFoundException;
import com.bytenest.sistema_de_chamado_crud.exceptions.ResolucaoNotFoundException;
import com.bytenest.sistema_de_chamado_crud.mappers.ChamadoMapper;
import com.bytenest.sistema_de_chamado_crud.repositories.ChamadoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChamadoService {

    private final ChamadoRepository chamadoRepository;
    private final ChamadoMapper chamadoMapper;

    @Autowired
    public ChamadoService(ChamadoRepository chamadoRepository, ChamadoMapper chamadoMapper) {
        this.chamadoRepository = chamadoRepository;
        this.chamadoMapper = chamadoMapper;
    }


    @Transactional
    public ChamadoAbertoResponseDto criarChamado(ChamadoCreateDto dto) {
        var chamado = chamadoMapper.paraEntidadeCreate(dto);
        return chamadoMapper.paraResponseAberto(chamadoRepository.save(chamado));
    }


    public List<ChamadoResponseDto> buscarTodosOsChamados() {
        return chamadoRepository.findAll()
                .stream().map(chamadoMapper::paraResponseAbertoOuFechado).toList();
    }


    public ChamadoResponseDto buscarChamadoPorId(Long id) {
        Chamado chamado = chamadoRepository
                .findById(id).orElseThrow(ChamadoNotFoundException::new);

        return chamadoMapper.paraResponseAbertoOuFechado(chamado);
    }


    public List<ChamadoResponseDto> buscarChamadoPorStatus(Status status) {
        return chamadoRepository
                .findByStatus(status).stream().map(chamadoMapper:: paraResponseAbertoOuFechado).toList();

    }


    public List<ChamadoResponseDto> buscarChamadosPorTituloContendo(String conteudo) {
        return chamadoRepository
                .findByTituloContainingIgnoreCase(conteudo)
                .stream()
                .map(chamadoMapper::paraResponseAbertoOuFechado).toList();
    }


    @Transactional
    public ChamadoResponseDto atualizarChamado(Long id, ChamadoUpdateDto dto){
        Chamado chamado = chamadoRepository
                .findById(id).orElseThrow(ChamadoNotFoundException::new);

        if(dto.titulo() != null) chamado.setTitulo(dto.titulo());
        if(dto.descricao() != null) chamado.setDescricao(dto.descricao());
        if(dto.prioridade() != null) chamado.setPrioridade(dto.prioridade());
        if(dto.status() != null) chamado.setStatus(dto.status());

        chamadoRepository.save(chamado);

        return chamadoMapper.paraResponseAbertoOuFechado(chamado);
    }


    @Transactional
    public void deletarChamado(Long id){
        Chamado chamado = chamadoRepository
                .findById(id).orElseThrow(ChamadoNotFoundException::new);

        chamadoRepository.delete(chamado);
    }


    @Transactional
    public ChamadoConcluidoResponseDto encerrarChamado(Long id, ChamadoUpdateDto dto){
        Chamado chamado = chamadoRepository
                .findById(id).orElseThrow(ChamadoNotFoundException::new);

        if(dto.resolucao() == null){
            throw new ResolucaoNotFoundException();
        }

        chamado.setResolucao(dto.resolucao());
        chamado.setStatus(Status.FECHADO);
        chamado.setDataFechamento(LocalDateTime.now());

        return chamadoMapper.paraResponseConcluido(chamadoRepository.save(chamado));
    }

}
