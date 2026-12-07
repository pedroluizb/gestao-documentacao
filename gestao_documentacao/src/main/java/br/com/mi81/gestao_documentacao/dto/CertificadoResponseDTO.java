package br.com.mi81.gestao_documentacao.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

public record CertificadoResponseDTO(

        @Schema(description = "Identificador do certificado", example = "1")
        Integer id,

        @Schema(description = "identificor do produto no qual o certificado se relaciona", example = "1")
        Integer produtoId,

        @Schema(description = "Número de emissao para validação do certificado", example = "EM001")
        String numeroEmissao,

        @Schema(description = "Orgão que emitiu o certificado", example = "INMETRO")
        String orgaoEmissor,

        @Schema(description = "Data em que o certificado foi emitido", example = "2026-12-01")
        LocalDate dataEmissao,

        @Schema(description = "Data de validade do certificado", example = "2028-12-01")
        LocalDate dataValidade
) {
}
