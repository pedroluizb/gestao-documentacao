package br.com.mi81.gestao_documentacao.mapper;

import br.com.mi81.gestao_documentacao.dto.DocumentoTecnicoRequestDTO;
import br.com.mi81.gestao_documentacao.dto.DocumentoTecnicoResponseDTO;
import br.com.mi81.gestao_documentacao.entity.DocumentoTecnico;
import br.com.mi81.gestao_documentacao.entity.Produto;

import org.springframework.stereotype.Component;

@Component
public class DocumentoTecnicoMapper {

    public DocumentoTecnico toEntity(
            DocumentoTecnicoRequestDTO dto, Produto produto) {

        DocumentoTecnico documento = new DocumentoTecnico();

        documento.setProduto(produto);
        documento.setTipo(dto.tipo());
        documento.setTitulo(dto.titulo());
        documento.setUrlArquivo(dto.urlArquivo());
        documento.setVersao(dto.versao());

        return documento;
    }

    public DocumentoTecnicoResponseDTO toResponseDTO(
            DocumentoTecnico documento) {

        return new DocumentoTecnicoResponseDTO(
                documento.getId(),
                documento.getProduto().getId(),
                documento.getTipo(),
                documento.getTitulo(),
                documento.getUrlArquivo(),
                documento.getVersao()
        );
    }
}