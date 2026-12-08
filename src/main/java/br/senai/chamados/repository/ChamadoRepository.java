package br.senai.chamados.repository;

import br.senai.chamados.entity.Chamado;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {

    @EntityGraph(attributePaths = "categoria")
    List<Chamado> findAllByOrderByIdAsc();

    @EntityGraph(attributePaths = "categoria")
    Optional<Chamado> findWithCategoriaById(Long id);
}
