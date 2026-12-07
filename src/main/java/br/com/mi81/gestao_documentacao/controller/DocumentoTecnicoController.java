
package br.com.mi81.gestao_documentacao.controller;

import br.com.mi81.gestao_documentacao.dto.DocumentoTecnicoRequestDTO;
import br.com.mi81.gestao_documentacao.dto.DocumentoTecnicoResponseDTO;
import br.com.mi81.gestao_documentacao.service.DocumentoTecnicoService;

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
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/documentos-tecnicos")
@Tag(name = "Documentos Técnicos",
        description = "Gerenciamento de documentos técnicos")
public class DocumentoTecnicoController {

    private final DocumentoTecnicoService service;

    public DocumentoTecnicoController(DocumentoTecnicoService service) {
        this.service = service;
    }

    /**
     * Cadastra um documento técnico vinculado a um produto.
     *
     * @param dto dados do documento técnico
     * @return documento cadastrado com localização do recurso
     */
    @PostMapping
    @Operation(summary = "Cadastrar documento técnico")
    @ApiResponses({
            @ApiResponse(responseCode = "201",
                    description = "Documento cadastrado com sucesso"),
            @ApiResponse(responseCode = "400",
                    description = "Dados inválidos"),
            @ApiResponse(responseCode = "404",
                    description = "Produto não encontrado")
    })
    public ResponseEntity<DocumentoTecnicoResponseDTO> cadastrar(
            @Valid @RequestBody DocumentoTecnicoRequestDTO dto) {

        DocumentoTecnicoResponseDTO documento = service.cadastrar(dto);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(documento.id())
                .toUri();

        return ResponseEntity.created(location).body(documento);
    }

    /**
     * Lista todos os documentos técnicos.
     *
     * @return lista de documentos
     */
    @GetMapping
    @Operation(summary = "Listar documentos técnicos")
    @ApiResponse(responseCode = "200", description = "Lista retornada")
    public ResponseEntity<Page<DocumentoTecnicoResponseDTO>> listarTodos(@PageableDefault(size = 10, sort = "id") Pageable pageable) {

        return ResponseEntity.ok(service.listarTodos(pageable));
    }

    /**
     * Busca um documento técnico pelo ID.
     *
     * @param id identificador do documento
     * @return documento encontrado
     */
    @GetMapping("/{id}")
    @Operation(summary = "Buscar documento técnico por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Documento encontrado"),
            @ApiResponse(responseCode = "404", description = "Documento não encontrado")
    })
    public ResponseEntity<DocumentoTecnicoResponseDTO> buscarPorId(
            @Parameter(description = "ID do documento", example = "1")
            @PathVariable Integer id) {

        return ResponseEntity.ok(service.buscarPorId(id));
    }

    /**
     * Atualiza um documento técnico.
     *
     * @param id identificador do documento
     * @param dto novos dados do documento
     * @return documento atualizado
     */
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar documento técnico")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Documento atualizado"),
            @ApiResponse(responseCode = "404", description = "Documento não encontrado")
    })
    public ResponseEntity<DocumentoTecnicoResponseDTO> atualizar(
            @PathVariable Integer id,
            @Valid @RequestBody DocumentoTecnicoRequestDTO dto) {

        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    /**
     * Exclui um documento técnico.
     *
     * @param id identificador do documento
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir documento técnico")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Documento excluído"),
            @ApiResponse(responseCode = "404", description = "Documento não encontrado")
    })
    public ResponseEntity<Void> excluir(@PathVariable Integer id) {

        service.excluir(id);

        return ResponseEntity.noContent().build();
    }
}
