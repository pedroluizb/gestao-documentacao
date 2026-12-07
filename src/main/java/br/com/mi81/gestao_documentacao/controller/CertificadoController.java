
package br.com.mi81.gestao_documentacao.controller;

import br.com.mi81.gestao_documentacao.dto.CertificadoRequestDTO;
import br.com.mi81.gestao_documentacao.dto.CertificadoResponseDTO;
import br.com.mi81.gestao_documentacao.service.CertificadoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/certificados")
@Tag(name = "Certificados", description = "Gerenciamento de certificados")
public class CertificadoController {

    private final CertificadoService service;

    public CertificadoController(CertificadoService service) {
        this.service = service;
    }

    /**
     * Cadastra um certificado associado a um produto.
     *
     * @param dto dados do certificado
     * @return certificado cadastrado
     */
    @PostMapping
    @Operation(summary = "Cadastrar certificado")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Certificado cadastrado"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "404", description = "Produto não encontrado")
    })
    public ResponseEntity<CertificadoResponseDTO> cadastrar(
            @Valid @RequestBody CertificadoRequestDTO dto) {

        return ResponseEntity.status(201).body(service.cadastrar(dto));
    }

    /**
     * Lista todos os certificados.
     *
     * @return lista de certificados
     */
    @GetMapping
    @Operation(summary = "Listar certificados")
    @ApiResponse(responseCode = "200", description = "Lista retornada")
    public ResponseEntity<Page<CertificadoResponseDTO>> listarTodos(@PageableDefault(size = 10, sort = "id")Pageable pageable) {

        return ResponseEntity.ok(service.listarTodos(pageable));
    }

    /**
     * Busca um certificado pelo ID.
     *
     * @param id identificador do certificado
     * @return certificado encontrado
     */
    @GetMapping("/{id}")
    @Operation(summary = "Buscar certificado por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Certificado encontrado"),
            @ApiResponse(responseCode = "404", description = "Certificado não encontrado")
    })
    public ResponseEntity<CertificadoResponseDTO> buscarPorId(
            @Parameter(description = "ID do certificado", example = "1")
            @PathVariable Integer id) {

        return ResponseEntity.ok(service.buscarPorId(id));
    }

    /**
     * Atualiza um certificado.
     *
     * @param id identificador do certificado
     * @param dto novos dados do certificado
     * @return certificado atualizado
     */
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar certificado")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Certificado atualizado"),
            @ApiResponse(responseCode = "404", description = "Registro não encontrado")
    })
    public ResponseEntity<CertificadoResponseDTO> atualizar(
            @PathVariable Integer id,
            @Valid @RequestBody CertificadoRequestDTO dto) {

        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    /**
     * Exclui um certificado.
     *
     * @param id identificador do certificado
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir certificado")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Certificado excluído"),
            @ApiResponse(responseCode = "404", description = "Certificado não encontrado")
    })
    public ResponseEntity<Void> excluir(@PathVariable Integer id) {

        service.excluir(id);

        return ResponseEntity.noContent().build();
    }
}
