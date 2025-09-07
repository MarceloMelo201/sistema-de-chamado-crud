package com.bytenest.sistema_de_chamado_crud.repositories;

import com.bytenest.sistema_de_chamado_crud.dtos.ChamadoDto;
import com.bytenest.sistema_de_chamado_crud.dtos.UsuarioDto;
import com.bytenest.sistema_de_chamado_crud.entities.Chamado;
import com.bytenest.sistema_de_chamado_crud.entities.Usuario;
import com.bytenest.sistema_de_chamado_crud.enums.Cargo;
import com.bytenest.sistema_de_chamado_crud.enums.Status;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import javax.sound.midi.Soundbank;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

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
    void findByStatus() {
        Usuario usuario = criarUsuario(new UsuarioDto("Marcelo", "login@test.com", Cargo.USUARIO));
        Chamado chamado = criarChamado(new ChamadoDto(
                "Problemas na impressora",
                "Solicito suporte do TI para verificar problemas na impressora",
                Status.ABERTO, usuario));

        Optional<Chamado> chamadoEncontrado = chamadoRepository.findByStatus(chamado.getStatus());
        System.out.println(chamadoEncontrado.toString());

        assertThat(chamadoEncontrado.isPresent()).isTrue();
    }

    @Test
    @DisplayName("Sucesso ao achar chamado buscando pelo titulo.")
    void findByTituloContainingIgnoreCase() {
        Usuario usuario = criarUsuario(new UsuarioDto("Marcos", "login123@test.com", Cargo.USUARIO));
        Chamado chamado = criarChamado(new ChamadoDto(
                "Problemas na impressora",
                "Solicito suporte do TI para verificar problemas na impressora",
                Status.ABERTO, usuario));

        Usuario usuario2 = criarUsuario(new UsuarioDto("Marcos Junior", "loginJunior@test.com", Cargo.USUARIO));
        Chamado chamado2 = criarChamado(new ChamadoDto(
                "Problemas no computador do RH",
                "Solicito suporte do TI para verificar problema na computador do RH.",
                Status.ABERTO, usuario));

        List<Chamado> chamadoList = chamadoRepository.findByTituloContainingIgnoreCase("Probl");

        for(Chamado c: chamadoList){
            System.out.println(c.toString());
        }
    }
    
    private Usuario criarUsuario(UsuarioDto dto){
        Usuario usuario = Usuario.builder()
                .nome(dto.nome())
                .email(dto.email())
                .cargo(dto.cargo())
                .build();

        this.entityManager.persist(usuario);
        return usuario;
    }

    private Chamado criarChamado(ChamadoDto dto){
        Chamado chamado = Chamado.builder()
                .titulo(dto.titulo())
                .descricao(dto.descricao())
                .status(dto.status())
                .usuario(dto.usuario())
                .build();

        this.entityManager.persist(chamado);
        return chamado;
    }
}