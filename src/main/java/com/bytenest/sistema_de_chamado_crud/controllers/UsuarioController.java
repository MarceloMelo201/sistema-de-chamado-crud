package com.bytenest.sistema_de_chamado_crud.controllers;

import com.bytenest.sistema_de_chamado_crud.dtos.usuario.UsuarioCreateDto;
import com.bytenest.sistema_de_chamado_crud.dtos.usuario.UsuarioResponseDto;
import com.bytenest.sistema_de_chamado_crud.dtos.usuario.UsuarioUpdateDto;
import com.bytenest.sistema_de_chamado_crud.services.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<?> criarUsuario(@Valid @RequestBody UsuarioCreateDto createDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.criarUsuario(createDto));
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDto>> buscarTodosOsUsuarios() {
        return ResponseEntity.status(HttpStatus.OK).body(usuarioService.buscarTodosOsUsuarios());
    }

    @GetMapping("/nome/{nome}")
    public ResponseEntity<List<UsuarioResponseDto>> buscarTodosOsUsuariosPorNome(@PathVariable String nome) {
        return ResponseEntity.status(HttpStatus.OK).body(usuarioService.buscarUsuariosPorNome(nome));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDto> buscarTodosOsUsuariosPorId(@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK).body(usuarioService.buscarUsuarioPorId(id));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<UsuarioResponseDto> buscarTodosOsUsuariosPorEmail(@PathVariable String email) {
        return ResponseEntity.status(HttpStatus.OK).body(usuarioService.buscarUsuarioPorEmail(email));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponseDto> atualizarUsuario(@PathVariable UUID id, @Valid @RequestBody UsuarioUpdateDto dto) {
        return ResponseEntity.status(HttpStatus.OK).body(usuarioService.atualizarUsuario(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarUsuario(@PathVariable UUID id) {
        usuarioService.deletarUsuarioPorId(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }


}
