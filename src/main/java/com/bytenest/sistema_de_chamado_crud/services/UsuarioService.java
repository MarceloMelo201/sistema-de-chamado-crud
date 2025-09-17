package com.bytenest.sistema_de_chamado_crud.services;

import com.bytenest.sistema_de_chamado_crud.dtos.usuario.UsuarioCreateDto;
import com.bytenest.sistema_de_chamado_crud.dtos.usuario.UsuarioResponseDto;
import com.bytenest.sistema_de_chamado_crud.dtos.usuario.UsuarioUpdateDto;
import com.bytenest.sistema_de_chamado_crud.entities.Usuario;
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
    public UsuarioResponseDto criarUsuario(UsuarioCreateDto dto){
        var usuario = usuarioMapper.paraEntidade(dto);
        usuarioRepository.save(usuario);
        return usuarioMapper.paraResponse(usuario);
    }


    public List<UsuarioResponseDto> buscarTodosOsUsuarios(){
        List<UsuarioResponseDto> usuarioList = usuarioRepository.findAll()
                .stream().map(usuarioMapper:: paraResponse).toList();

        return usuarioList;
    }


    public List<UsuarioResponseDto> buscarUsuariosPorNome(String nome){
        List<UsuarioResponseDto> usuarioList = usuarioRepository.findByNomeContainingIgnoreCase(nome)
                .stream().map(usuarioMapper:: paraResponse).toList();

        return usuarioList;
    }


    public Optional<UsuarioResponseDto> buscarUsuarioPorID(UUID id){
        Optional<UsuarioResponseDto> usuario = usuarioRepository
                .findById(id).map(usuarioMapper:: paraResponse);

        return usuario;
    }


    public Optional<UsuarioResponseDto> buscarUsuarioPorEmail(String email){
        Optional<UsuarioResponseDto> usuario = usuarioRepository
                .findByEmail(email).map(usuarioMapper:: paraResponse);

        return usuario;
    }


    @Transactional
    public UsuarioResponseDto atualizarUsuario(UsuarioUpdateDto dto, UUID id){
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com id: "+ id));

        if (dto.nome() != null) usuario.setNome(dto.nome());
        if (dto.email() != null) usuario.setEmail(dto.email());
        if(dto.cargo() != null) usuario.setCargo(dto.cargo());

        usuarioRepository.save(usuario);

        return usuarioMapper.paraResponse(usuario);
    }


    @Transactional
    public void deletarUsuarioPorId(UUID id){
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com id: "+ id));

        usuarioRepository.delete(usuario);
    }

}
