package com.bytenest.sistema_de_chamado_crud.entities;

import com.bytenest.sistema_de_chamado_crud.enums.Cargo;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Builder
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable = false)
    private UUID id;

    private String nome;

    @Column(unique = true)
    private String email;

    private Cargo cargo;


}
