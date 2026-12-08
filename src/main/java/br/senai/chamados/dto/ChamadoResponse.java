package br.senai.chamados.dto;

import br.senai.chamados.entity.Chamado;
import br.senai.chamados.entity.Prioridade;
import br.senai.chamados.entity.StatusChamado;

import java.time.LocalDateTime;

public record ChamadoResponse(
        Long id,
        String titulo,
        String descricao,
        String local,
        Prioridade prioridade,
        StatusChamado status,
        LocalDateTime dataAbertura,
        CategoriaResumoResponse categoria
) {

    public static ChamadoResponse de(Chamado chamado) {
        return new ChamadoResponse(
                chamado.getId(),
                chamado.getTitulo(),
                chamado.getDescricao(),
                chamado.getLocal(),
                chamado.getPrioridade(),
                chamado.getStatus(),
                chamado.getDataAbertura(),
                CategoriaResumoResponse.de(chamado.getCategoria()));
    }
}
