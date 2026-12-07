
package br.com.mi81.gestao_documentacao.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Schema(description = "Dados necessários para cadastrar ou atualizar um produto")
public record ProdutoRequestDTO(

        @Schema(description = "Número de série único do produto",
                example = "WEG001", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank
        String numeroSerie,

        @Schema(description = "Modelo do produto",
                example = "Motor W22", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank
        String modelo,

        @Schema(description = "Linha de produção do produto",
                example = "Motores", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank
        String linhaProducao,

        @Schema(description = "Data de fabricação",
                example = "2026-12-01", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull
        LocalDate dataFabricacao
) {
}
