
package br.com.mi81.gestao_documentacao.exception;

import br.com.mi81.gestao_documentacao.enums.ErroApi;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    public record ErroResponse(
            LocalDateTime data,
            int status,
            String erro,
            String mensagem
    ) {}

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ErroResponse> tratarApiException(
            ApiException ex) {

        ErroApi erro = ex.getErro();

        ErroResponse resposta = new ErroResponse(
                LocalDateTime.now(),
                erro.getStatus().value(),
                erro.getStatus().getReasonPhrase(),
                erro.getMensagem()
        );

        return ResponseEntity
                .status(erro.getStatus())
                .body(resposta);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErroResponse> tratarIntegridade(
            DataIntegrityViolationException ex) {

        ErroResponse resposta = new ErroResponse(
                LocalDateTime.now(),
                HttpStatus.CONFLICT.value(),
                "Conflict",
                "Violação de integridade dos dados"
        );

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(resposta);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponse> tratarValidacao(
            MethodArgumentNotValidException ex) {

        String mensagem = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(erro -> erro.getField() + ": "
                        + erro.getDefaultMessage())
                .findFirst()
                .orElse("Dados inválidos");

        ErroResponse resposta = new ErroResponse(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",
                mensagem
        );

        return ResponseEntity
                .badRequest()
                .body(resposta);
    }
}
