
package br.com.mi81.gestao_documentacao.repository;

import br.com.mi81.gestao_documentacao.entity.Produto;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository
        extends JpaRepository<Produto, Integer> {

    boolean existsByNumeroSerie(String numeroSerie);

    boolean existsByNumeroSerieAndIdNot(
            String numeroSerie, Integer id);

    java.util.Optional<Produto> findByNumeroSerie(String numeroSerie);
}
