package com.bytenest.sistema_de_chamado_crud.repositories;

import com.bytenest.sistema_de_chamado_crud.dtos.usuario.UsuarioCreateDto;
import com.bytenest.sistema_de_chamado_crud.entities.Usuario;
import com.bytenest.sistema_de_chamado_crud.enums.Cargo;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class UsuarioRepositoryTest {

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    EntityManager entityManager;


    @Test
    @DisplayName("Sucesso ao achar usuário pelo email.")
    void findByEmail() {
        Usuario usuarioTestEmail = criarUsuario(new UsuarioCreateDto("Marcelo", "login@test.com", Cargo.USUARIO));

        Optional<Usuario> usuarioEncontrado = usuarioRepository.findByEmail(usuarioTestEmail.getEmail());
        assertThat(usuarioEncontrado.isPresent()).isTrue();
        System.out.println(usuarioEncontrado.toString());
    }


    @Test
    @DisplayName("Sucesso ao achar usuários contendo nome informado.")
    void findByNomeContainingIgnoreCase() {
        UsuarioCreateDto dtoTestNome1 = new UsuarioCreateDto("Marcelinho", "teste1234@test.com", Cargo.USUARIO);
        UsuarioCreateDto dtoTestNome2 = new UsuarioCreateDto("Marcelo", "login123@test.com.br", Cargo.USUARIO);
        UsuarioCreateDto dtoTestNome3 = new UsuarioCreateDto("Marcos", "loginMarcos123@test.com", Cargo.USUARIO);

        List<UsuarioCreateDto> lista = List.of(dtoTestNome1, dtoTestNome2, dtoTestNome3);

        for (UsuarioCreateDto u: lista){
           Usuario usuario = criarUsuario(u);
        }

        List<Usuario> listaUsuarios = usuarioRepository.findByNomeContainingIgnoreCase("mar");
        for(Usuario u: listaUsuarios){
            System.out.println(u.toString());
        }

        assertThat(listaUsuarios.isEmpty()).isFalse();
    }

    @Test
    @DisplayName("Sucesso ao achar email procurado.")
    void findEmailByEmail() {
        UsuarioCreateDto dtoTestNome1 = new UsuarioCreateDto("teste", "teste12347@test.com", Cargo.USUARIO);
        Usuario usuario = criarUsuario(dtoTestNome1);

        assertThat(usuarioRepository.existsByEmail(usuario.getEmail())).isTrue();
    }

    private Usuario criarUsuario(UsuarioCreateDto dto){
        Usuario usuario = Usuario.builder()
                .nome(dto.nome())
                .email(dto.email())
                .cargo(dto.cargo())
                .build();

        this.entityManager.persist(usuario);
        return usuario;
    }
}