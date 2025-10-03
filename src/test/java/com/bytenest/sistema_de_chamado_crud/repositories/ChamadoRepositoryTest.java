package com.bytenest.sistema_de_chamado_crud.repositories;

import com.bytenest.sistema_de_chamado_crud.dtos.chamado.ChamadoCreateDto;
import com.bytenest.sistema_de_chamado_crud.dtos.usuario.UsuarioCreateDto;
import com.bytenest.sistema_de_chamado_crud.entities.Chamado;
import com.bytenest.sistema_de_chamado_crud.entities.Usuario;
import com.bytenest.sistema_de_chamado_crud.enums.Cargo;
import com.bytenest.sistema_de_chamado_crud.enums.Prioridade;
import com.bytenest.sistema_de_chamado_crud.enums.Status;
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
class ChamadoRepositoryTest {

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    ChamadoRepository chamadoRepository;

    @Autowired
    EntityManager entityManager;


    @Test
    @DisplayName("Sucesso ao achar chamado pelo status.")
    void findAllByStatus() {
        Usuario usuario = criarUsuario(new UsuarioCreateDto("Marcelo", "login@test.com", Cargo.USUARIO));
        Chamado chamado = criarChamado(new ChamadoCreateDto(
                "Problemas na impressora",
                "Solicito suporte do TI para verificar problemas na impressora",
                Prioridade.MEDIA, usuario.getId()));

        Optional<Chamado> chamadoEncontrado = chamadoRepository.findOneByStatus(chamado.getStatus());
        System.out.println(chamadoEncontrado.toString());

        assertThat(chamadoEncontrado.isPresent()).isTrue();
    }

    @Test
    @DisplayName("Sucesso ao achar chamado buscando pelo titulo.")
    void findByTituloContainingIgnoreCase() {
        Usuario usuario = criarUsuario(new UsuarioCreateDto("Marcos", "login123@test.com", Cargo.USUARIO));
        Chamado chamado = criarChamado(new ChamadoCreateDto(
                "Problemas na impressora",
                "Solicito suporte do TI para verificar problemas na impressora",
                Prioridade.MEDIA, usuario.getId()));

        Usuario usuario2 = criarUsuario(new UsuarioCreateDto("Marcos Junior", "loginJunior@test.com", Cargo.USUARIO));
        Chamado chamado2 = criarChamado(new ChamadoCreateDto(
                "Problemas no computador do RH",
                "Solicito suporte do TI para verificar problema na computador do RH.",
                Prioridade.MEDIA, usuario.getId()));

        List<Chamado> chamadoList = chamadoRepository.findByTituloContainingIgnoreCase("Probl");

        for(Chamado c: chamadoList){
            System.out.println(c.toString());
        }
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

    private Chamado criarChamado(ChamadoCreateDto dto){
        var usuario = usuarioRepository.findById(dto.usuarioId()).orElseThrow();
        Chamado chamado = Chamado.builder()
                .titulo(dto.titulo())
                .descricao(dto.descricao())
                .prioridade(dto.prioridade())
                .usuario(usuario)
                .build();

        this.entityManager.persist(chamado);
        return chamado;
    }
}