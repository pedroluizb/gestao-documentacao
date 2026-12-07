package br.com.mi81.gestao_documentacao.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DocumentoTecnicoRequestDTO(

        @Schema(description = "Id do produto com qual o documento se relaciona",
                example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull
        Integer produtoId,

        @Schema(description = "Tipo do documento", example = "Manual",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank
        String tipo,

        @Schema(description = "Titulo do documento", example = "Manual de motores WEG",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank
        String titulo,

        @Schema(description = "Url do arquivo do documento", example = "https//:manual.com/manual.pdf",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank
        String urlArquivo,

        @Schema(description = "Numero da versão do documento", example = "1.0",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank
        String versao
) {
}
