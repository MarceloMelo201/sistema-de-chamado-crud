package com.bytenest.sistema_de_chamado_crud.mappers;

import com.bytenest.sistema_de_chamado_crud.dtos.usuario.UsuarioCreateDto;
import com.bytenest.sistema_de_chamado_crud.dtos.usuario.UsuarioResponseDto;
import com.bytenest.sistema_de_chamado_crud.entities.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public Usuario paraEntidade(UsuarioCreateDto dto){
        Usuario usuario = Usuario
                .builder()
                .nome(dto.nome())
                .email(dto.email())
                .cargo(dto.cargo())
                .build();

        return usuario;
    }


    public UsuarioResponseDto paraResponse(Usuario usuario){
        UsuarioResponseDto dto = new UsuarioResponseDto(usuario.getNome(), usuario.getCargo());
        return dto;
    }
}
