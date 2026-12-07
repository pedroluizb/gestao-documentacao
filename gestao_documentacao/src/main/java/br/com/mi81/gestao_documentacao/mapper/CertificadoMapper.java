package br.com.mi81.gestao_documentacao.mapper;

import br.com.mi81.gestao_documentacao.dto.CertificadoRequestDTO;
import br.com.mi81.gestao_documentacao.dto.CertificadoResponseDTO;
import br.com.mi81.gestao_documentacao.entity.Certificado;
import br.com.mi81.gestao_documentacao.entity.Produto;

import org.springframework.stereotype.Component;

@Component
public class CertificadoMapper {

    public Certificado toEntity(CertificadoRequestDTO dto, Produto produto) {

        Certificado certificado = new Certificado();

        certificado.setProduto(produto);
        certificado.setNumeroEmissao(dto.numeroEmissao());
        certificado.setOrgaoEmissor(dto.orgaoEmissor());
        certificado.setDataEmissao(dto.dataEmissao());
        certificado.setDataValidade(dto.dataValidade());

        return certificado;
    }

    public CertificadoResponseDTO toResponseDTO(Certificado certificado) {

        return new CertificadoResponseDTO(
                certificado.getId(),
                certificado.getProduto().getId(),
                certificado.getNumeroEmissao(),
                certificado.getOrgaoEmissor(),
                certificado.getDataEmissao(),
                certificado.getDataValidade()
        );
    }
}