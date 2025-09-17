package com.bytenest.sistema_de_chamado_crud.services;

import com.bytenest.sistema_de_chamado_crud.dtos.usuario.UsuarioCreateDto;
import com.bytenest.sistema_de_chamado_crud.dtos.usuario.UsuarioResponseDto;
import com.bytenest.sistema_de_chamado_crud.dtos.usuario.UsuarioUpdateDto;
import com.bytenest.sistema_de_chamado_crud.entities.Usuario;
import com.bytenest.sistema_de_chamado_crud.exceptions.EmailAlreadyExistsException;
import com.bytenest.sistema_de_chamado_crud.exceptions.UsuarioNotFoundException;
import com.bytenest.sistema_de_chamado_crud.mappers.UsuarioMapper;
import com.bytenest.sistema_de_chamado_crud.repositories.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    @Autowired
    public UsuarioService(UsuarioRepository usuarioRepository, UsuarioMapper usuarioMapper) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioMapper = usuarioMapper;
    }


    @Transactional
    public UsuarioResponseDto criarUsuario(UsuarioCreateDto dto) {
        if (usuarioRepository.existsByEmail(dto.email())) {
            throw new EmailAlreadyExistsException();
        }

        var usuario = usuarioMapper.paraEntidade(dto);
        usuarioRepository.save(usuario);
        return usuarioMapper.paraResponse(usuario);
    }


    public List<UsuarioResponseDto> buscarTodosOsUsuarios() {
        List<UsuarioResponseDto> usuarioList = usuarioRepository.findAll()
                .stream().map(usuarioMapper::paraResponse).toList();

        return usuarioList;
    }


    public List<UsuarioResponseDto> buscarUsuariosPorNome(String nome) {
        List<UsuarioResponseDto> usuarioList = usuarioRepository.findByNomeContainingIgnoreCase(nome)
                .stream().map(usuarioMapper::paraResponse).toList();

        return usuarioList;
    }


    public UsuarioResponseDto buscarUsuarioPorID(UUID id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(UsuarioNotFoundException::new);

        UsuarioResponseDto usuarioResponse = usuarioMapper.paraResponse(usuario);
        return usuarioResponse;
    }


    public UsuarioResponseDto buscarUsuarioPorEmail(String email) {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(UsuarioNotFoundException::new);

        UsuarioResponseDto usuarioResponse = usuarioMapper.paraResponse(usuario);
        return usuarioResponse;
    }


    @Transactional
    public UsuarioResponseDto atualizarUsuario(UsuarioUpdateDto dto, UUID id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(UsuarioNotFoundException::new);

        if (dto.nome() != null) usuario.setNome(dto.nome());
        if (dto.email() != null) usuario.setEmail(dto.email());
        if (dto.cargo() != null) usuario.setCargo(dto.cargo());

        usuarioRepository.save(usuario);

        return usuarioMapper.paraResponse(usuario);
    }


    @Transactional
    public void deletarUsuarioPorId(UUID id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(UsuarioNotFoundException::new);

        usuarioRepository.delete(usuario);
    }

}
