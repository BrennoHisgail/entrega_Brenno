package br.senai.chamados.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErroResponse(LocalDateTime dataHora, int status, String mensagem, List<String> erros) {

    public ErroResponse(int status, String mensagem) {
        this(LocalDateTime.now(), status, mensagem, null);
    }

    public ErroResponse(int status, String mensagem, List<String> erros) {
        this(LocalDateTime.now(), status, mensagem, erros);
    }
}
