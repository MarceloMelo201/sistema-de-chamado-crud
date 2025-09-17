package com.bytenest.sistema_de_chamado_crud.infra;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.List;

@Builder
public record RestApiError(

        @JsonFormat(pattern = "dd-MM-yyyy HH:mm:ss")
        LocalDateTime timeStamp,

        Integer codigo,

        HttpStatus status,

        List<String> erros

) {
}
