package br.senai.chamados.dto;

import br.senai.chamados.entity.Categoria;

public record CategoriaResumoResponse(Long id, String nome) {

    public static CategoriaResumoResponse de(Categoria categoria) {
        return new CategoriaResumoResponse(categoria.getId(), categoria.getNome());
    }
}
