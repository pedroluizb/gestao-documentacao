package br.com.mi81.gestao_documentacao.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CertificadoRequestDTO(

     @Schema(description = "Id do produto com qual o certificado se relaciona",
             example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull
    Integer produtoId,

     @Schema(description = "Número de emissao para validação do certificado",
             example = "EM001", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank
    String numeroEmissao,

     @Schema(description = "Orgão que emitiu o certificado",
             example = "INMETRO", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank
    String orgaoEmissor,

     @Schema(description = "Data em que o certificado foi emitido",
             example = "2026-12-01", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull
    LocalDate dataEmissao,

     @Schema(description = "Data de validade do certificado",
             example = "2028-12-01")
    LocalDate dataValidade

){}
