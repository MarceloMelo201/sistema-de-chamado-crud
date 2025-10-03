package com.bytenest.sistema_de_chamado_crud.services;


import com.bytenest.sistema_de_chamado_crud.dtos.usuario.UsuarioCreateDto;
import com.bytenest.sistema_de_chamado_crud.dtos.usuario.UsuarioResponseDto;
import com.bytenest.sistema_de_chamado_crud.entities.Usuario;
import com.bytenest.sistema_de_chamado_crud.enums.Cargo;
import com.bytenest.sistema_de_chamado_crud.mappers.UsuarioMapper;
import com.bytenest.sistema_de_chamado_crud.repositories.UsuarioRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {
    @Mock
    UsuarioRepository usuarioRepository;

    @Mock
    UsuarioMapper usuarioMapper;

    @InjectMocks
    UsuarioService usuarioService;
    
    @Nested
    class criarUsuario{

        @Test
        @DisplayName("Deve criar um usuário com sucesso.")
        void deveCriarUmUsuarioComSucesso() {

            UsuarioCreateDto dto = new UsuarioCreateDto("marcelo", "email@email.com", Cargo.USUARIO);
            Usuario usuario = new Usuario(UUID.randomUUID(), "marcelo", "email@email.com", Cargo.USUARIO);
            Usuario salvo = new Usuario(UUID.randomUUID(), "marcelo", "email@email.com", Cargo.USUARIO);

            when(usuarioMapper.paraEntidade(dto)).thenReturn(usuario);
            when(usuarioRepository.save(usuario)).thenReturn(salvo);
            when(usuarioMapper.paraResponse(usuario)).thenReturn(new UsuarioResponseDto("marcelo", Cargo.USUARIO));

            UsuarioResponseDto usuarioResponseDto = usuarioService.criarUsuario(dto);

            assertEquals("marcelo", usuarioResponseDto.nome());
            assertEquals(Cargo.USUARIO, usuarioResponseDto.cargo());
            assertNotNull(usuario.getId());
            verify(usuarioRepository, times(1)).save(usuario);

        }

        @Test
        @DisplayName("Deve lançar exceção quando o erro ocorre.")
        void deveLancarExcecaoQuandoOErroOcorre() {
        }
    }

}