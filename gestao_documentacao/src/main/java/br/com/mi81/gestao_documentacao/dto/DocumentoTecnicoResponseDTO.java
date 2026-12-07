package br.com.mi81.gestao_documentacao.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados retornados na consulta de um documento")
public record DocumentoTecnicoResponseDTO(

        @Schema(description = "Identificador do documento", example = "1")
        Integer id,

        @Schema(description = "Id do produto com qual o documento se relaciona", example = "1")
        Integer produtoId,

        @Schema(description = "Tipo do documento", example = "Manual")
        String tipo,

        @Schema(description = "Titulo do documento", example = "Manual de motores WEG")
        String titulo,

        @Schema(description = "Url do arquivo do documento", example = "https//:manual.com/manual.pdf")
        String urlArquivo,

        @Schema(description = "Numero da versão do documento", example = "1.0")
        String versao
) {
}
