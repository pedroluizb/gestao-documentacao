
package br.com.mi81.gestao_documentacao.repository;

import br.com.mi81.gestao_documentacao.entity.Certificado;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CertificadoRepository
        extends JpaRepository<Certificado, Integer> {

    boolean existsByNumeroEmissao(String numeroEmissao);

    boolean existsByNumeroEmissaoAndIdNot(
            String numeroEmissao, Integer id);
}
