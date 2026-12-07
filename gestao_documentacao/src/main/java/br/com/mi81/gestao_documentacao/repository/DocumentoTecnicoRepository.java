package br.com.mi81.gestao_documentacao.repository;

import br.com.mi81.gestao_documentacao.entity.DocumentoTecnico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentoTecnicoRepository extends JpaRepository<DocumentoTecnico, Integer> {
}
