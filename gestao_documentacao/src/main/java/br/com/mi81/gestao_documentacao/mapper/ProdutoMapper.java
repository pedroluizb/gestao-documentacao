package br.com.mi81.gestao_documentacao.mapper;

import br.com.mi81.gestao_documentacao.dto.ProdutoRequestDTO;
import br.com.mi81.gestao_documentacao.dto.ProdutoResponseDTO;
import br.com.mi81.gestao_documentacao.entity.Produto;

import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class ProdutoMapper {

    private final CertificadoMapper certificadoMapper;
    private final DocumentoTecnicoMapper documentoMapper;

    public ProdutoMapper(
            CertificadoMapper certificadoMapper,
            DocumentoTecnicoMapper documentoMapper) {

        this.certificadoMapper = certificadoMapper;
        this.documentoMapper = documentoMapper;
    }

    public Produto toEntity(ProdutoRequestDTO dto) {

        Produto produto = new Produto();

        produto.setNumeroSerie(dto.numeroSerie());
        produto.setModelo(dto.modelo());
        produto.setLinhaProducao(dto.linhaProducao());
        produto.setDataFabricacao(dto.dataFabricacao());

        return produto;
    }

    public ProdutoResponseDTO toResponseDTO(Produto produto) {

        return new ProdutoResponseDTO(
                produto.getId(),
                produto.getNumeroSerie(),
                produto.getModelo(),
                produto.getLinhaProducao(),
                produto.getDataFabricacao(),

                produto.getCertificados().stream()
                        .map(certificadoMapper::toResponseDTO)
                        .collect(Collectors.toSet()),

                produto.getDocumentosTecnicos().stream()
                        .map(documentoMapper::toResponseDTO)
                        .collect(Collectors.toSet())
        );
    }
}