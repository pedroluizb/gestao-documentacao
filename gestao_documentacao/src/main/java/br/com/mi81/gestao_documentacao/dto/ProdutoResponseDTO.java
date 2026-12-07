
package br.com.mi81.gestao_documentacao.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.util.Set;

@Schema(description = "Dados retornados na consulta de um produto")
public record ProdutoResponseDTO(

        @Schema(description = "Identificador do produto", example = "1")
        Integer id,

        @Schema(description = "Número de série", example = "WEG001")
        String numeroSerie,

        @Schema(description = "Modelo do produto", example = "Motor W22")
        String modelo,

        @Schema(description = "Linha de produção", example = "Motores")
        String linhaProducao,

        @Schema(description = "Data de fabricação", example = "2026-12-01")
        LocalDate dataFabricacao,

        @Schema(description = "Certificados associados ao produto")
        Set<CertificadoResponseDTO> certificados,

        @Schema(description = "Documentos técnicos associados ao produto")
        Set<DocumentoTecnicoResponseDTO> documentosTecnicos
) {
}
