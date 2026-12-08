package br.senai.chamados.service;

import br.senai.chamados.dto.ChamadoAtualizacaoRequest;
import br.senai.chamados.dto.ChamadoRequest;
import br.senai.chamados.dto.ChamadoResponse;
import br.senai.chamados.entity.Categoria;
import br.senai.chamados.entity.Chamado;
import br.senai.chamados.entity.StatusChamado;
import br.senai.chamados.exception.RecursoNaoEncontradoException;
import br.senai.chamados.repository.ChamadoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class ChamadoService {

    private final ChamadoRepository chamadoRepository;
    private final CategoriaService categoriaService;

    public ChamadoService(ChamadoRepository chamadoRepository, CategoriaService categoriaService) {
        this.chamadoRepository = chamadoRepository;
        this.categoriaService = categoriaService;
    }

    @Transactional
    public ChamadoResponse cadastrar(ChamadoRequest request) {
        Categoria categoria = categoriaService.buscarEntidade(request.categoriaId());

        Chamado chamado = new Chamado();
        chamado.setTitulo(request.titulo().trim());
        chamado.setDescricao(request.descricao());
        chamado.setLocal(request.local().trim());
        chamado.setPrioridade(request.prioridade());
        chamado.setCategoria(categoria);
        chamado.setStatus(StatusChamado.ABERTO);
        chamado.setDataAbertura(LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS));

        return ChamadoResponse.de(chamadoRepository.save(chamado));
    }

    @Transactional(readOnly = true)
    public List<ChamadoResponse> listar() {
        return chamadoRepository.findAllByOrderByIdAsc().stream()
                .map(ChamadoResponse::de)
                .toList();
    }

    @Transactional(readOnly = true)
    public ChamadoResponse buscarPorId(Long id) {
        return ChamadoResponse.de(buscarEntidade(id));
    }

    @Transactional
    public ChamadoResponse atualizar(Long id, ChamadoAtualizacaoRequest request) {
        Chamado chamado = buscarEntidade(id);
        Categoria categoria = categoriaService.buscarEntidade(request.categoriaId());

        chamado.setTitulo(request.titulo().trim());
        chamado.setDescricao(request.descricao());
        chamado.setLocal(request.local().trim());
        chamado.setPrioridade(request.prioridade());
        chamado.setStatus(request.status());
        chamado.setCategoria(categoria);

        return ChamadoResponse.de(chamadoRepository.save(chamado));
    }

    @Transactional
    public void excluir(Long id) {
        chamadoRepository.delete(buscarEntidade(id));
    }

    private Chamado buscarEntidade(Long id) {
        return chamadoRepository.findWithCategoriaById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Chamado não encontrado: " + id));
    }
}
