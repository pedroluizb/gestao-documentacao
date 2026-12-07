
package br.com.mi81.gestao_documentacao.exception;

import br.com.mi81.gestao_documentacao.enums.ErroApi;

public class ApiException extends RuntimeException {

    private final ErroApi erro;

    public ApiException(ErroApi erro) {
        super(erro.getMensagem());
        this.erro = erro;
    }

    public ErroApi getErro() {
        return erro;
    }
}
