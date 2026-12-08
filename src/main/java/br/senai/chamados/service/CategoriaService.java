package br.senai.chamados.service;

import br.senai.chamados.dto.CategoriaRequest;
import br.senai.chamados.dto.CategoriaResponse;
import br.senai.chamados.entity.Categoria;
import br.senai.chamados.exception.RecursoNaoEncontradoException;
import br.senai.chamados.repository.CategoriaRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional
    public CategoriaResponse cadastrar(CategoriaRequest request) {
        Categoria categoria = new Categoria();
        categoria.setNome(request.nome().trim());
        categoria.setDescricao(request.descricao());
        return CategoriaResponse.de(categoriaRepository.save(categoria));
    }

    @Transactional(readOnly = true)
    public List<CategoriaResponse> listar() {
        return categoriaRepository.findAll(Sort.by("id")).stream()
                .map(CategoriaResponse::de)
                .toList();
    }

    Categoria buscarEntidade(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada: " + id));
    }
}
