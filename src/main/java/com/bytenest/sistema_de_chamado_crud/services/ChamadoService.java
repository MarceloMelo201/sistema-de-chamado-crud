package com.bytenest.sistema_de_chamado_crud.services;

import com.bytenest.sistema_de_chamado_crud.repositories.ChamadoRepository;
import org.springframework.stereotype.Service;

@Service
public class ChamadoService {

    private final ChamadoRepository chamadoRepository;

    public ChamadoService(ChamadoRepository chamadoRepository) {
        this.chamadoRepository = chamadoRepository;
    }




}
