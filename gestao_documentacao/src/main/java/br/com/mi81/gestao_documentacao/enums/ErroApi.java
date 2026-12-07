
package br.com.mi81.gestao_documentacao.enums;

import org.springframework.http.HttpStatus;

public enum ErroApi {

    PRODUTO_NAO_ENCONTRADO(
            HttpStatus.NOT_FOUND,
            "Produto não encontrado"
    ),

    CERTIFICADO_NAO_ENCONTRADO(
            HttpStatus.NOT_FOUND,
            "Certificado não encontrado"
    ),

    DOCUMENTO_NAO_ENCONTRADO(
            HttpStatus.NOT_FOUND,
            "Documento técnico não encontrado"
    ),

    NUMERO_SERIE_DUPLICADO(
            HttpStatus.CONFLICT,
            "Já existe um produto com esse número de série"
    ),

    NUMERO_EMISSAO_DUPLICADO(
            HttpStatus.CONFLICT,
            "Já existe um certificado com esse número de emissão"
    );

    private final HttpStatus status;
    private final String mensagem;

    ErroApi(HttpStatus status, String mensagem) {
        this.status = status;
        this.mensagem = mensagem;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getMensagem() {
        return mensagem;
    }
}
