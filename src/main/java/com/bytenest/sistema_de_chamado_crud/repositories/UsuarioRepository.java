package com.bytenest.sistema_de_chamado_crud.repositories;

import com.bytenest.sistema_de_chamado_crud.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UsuarioRepository extends JpaRepository<Usuario, UUID> {

    Optional<Usuario> findByEmail(String email);
}
