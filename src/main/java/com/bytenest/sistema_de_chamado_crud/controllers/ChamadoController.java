package com.bytenest.sistema_de_chamado_crud.controllers;

import com.bytenest.sistema_de_chamado_crud.dtos.chamado.ChamadoCreateDto;
import com.bytenest.sistema_de_chamado_crud.dtos.chamado.ChamadoResponseDto;
import com.bytenest.sistema_de_chamado_crud.dtos.chamado.ChamadoUpdateDto;
import com.bytenest.sistema_de_chamado_crud.enums.Status;
import com.bytenest.sistema_de_chamado_crud.services.ChamadoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {

    @Autowired
    private final ChamadoService chamadoService;

    public ChamadoController(ChamadoService chamadoService) {
        this.chamadoService = chamadoService;
    }

    @PostMapping
    public ResponseEntity<?> criarChamado(@Valid @RequestBody ChamadoCreateDto dto) {
        ChamadoResponseDto chamadoResponseDto = chamadoService.criarChamado(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(chamadoResponseDto);
    }

    @GetMapping
    public ResponseEntity<List<ChamadoResponseDto>> buscarTodosOsChamados() {
        List<ChamadoResponseDto> chamadoResponseDtoList = chamadoService.buscarTodosOsChamados();
        return ResponseEntity.status(HttpStatus.OK).body(chamadoResponseDtoList);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<ChamadoResponseDto>> buscarChamadoPorStatus(@PathVariable Status status){
        List<ChamadoResponseDto> chamadoResponseDtoList = chamadoService.buscarChamadoPorStatus(status);
        return ResponseEntity.status(HttpStatus.OK).body(chamadoResponseDtoList);
    }

    @GetMapping("/titulo/{titulo}")
    public ResponseEntity<List<ChamadoResponseDto>> buscarChamadoPorTituloContendo(@PathVariable String conteudo){
        List<ChamadoResponseDto> chamadoResponseDtoList = chamadoService.buscarChamadosPorTituloContendo(conteudo);
        return ResponseEntity.status(HttpStatus.OK).body(chamadoResponseDtoList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChamadoResponseDto> atualizarChamado(@PathVariable Long id, @RequestBody ChamadoUpdateDto dto) {
        ChamadoResponseDto chamadoResponseDto = chamadoService.atualizarChamado(id, dto);
        return ResponseEntity.status(HttpStatus.OK).body(chamadoResponseDto);
    }

    @PutMapping("/encerrar/{id}")
    public ResponseEntity<ChamadoResponseDto> encerrarChamado(@PathVariable Long id, @RequestBody ChamadoUpdateDto dto){
        ChamadoResponseDto chamadoResponseDto = chamadoService.encerrarChamado(id, dto);
        return ResponseEntity.status(HttpStatus.OK).body(chamadoResponseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarChamado(@PathVariable long id){
        chamadoService.deletarChamado(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
