
package br.com.mi81.gestao_documentacao.controller;

import br.com.mi81.gestao_documentacao.dto.ProdutoRequestDTO;
import br.com.mi81.gestao_documentacao.dto.ProdutoResponseDTO;
import br.com.mi81.gestao_documentacao.service.ProdutoService;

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
@RequestMapping("/produtos")
@Tag(name = "Produtos", description = "Gerenciamento de produtos")
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    /**
     * Cadastra um novo produto.
     *
     * @param dto dados do produto
     * @return produto cadastrado
     */
    @PostMapping
    @Operation(summary = "Cadastrar produto",
            description = "Realiza o cadastro de um novo produto")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Produto cadastrado"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "409", description = "Número de série já cadastrado")
    })
    public ResponseEntity<ProdutoResponseDTO> cadastrar(
            @Valid @RequestBody ProdutoRequestDTO dto) {

        return ResponseEntity.status(201).body(service.cadastrar(dto));
    }

    /**
     * Lista todos os produtos cadastrados.
     *
     * @return lista de produtos
     */
    @GetMapping
    @Operation(summary = "Listar produtos",
            description = "Retorna todos os produtos cadastrados")
    @ApiResponse(responseCode = "200", description = "Produtos encontrados")
    public ResponseEntity<Page<ProdutoResponseDTO>> listarTodos(@PageableDefault(size = 10, sort = "id") Pageable pageable) {

        return ResponseEntity.ok(service.listarTodos(pageable));
    }

    /**
     * Busca um produto pelo identificador.
     *
     * @param id identificador do produto
     * @return produto encontrado
     */
    @GetMapping("/{id}")
    @Operation(summary = "Buscar produto por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Produto encontrado"),
            @ApiResponse(responseCode = "404", description = "Produto não encontrado")
    })
    public ResponseEntity<ProdutoResponseDTO> buscarPorId(
            @Parameter(description = "ID do produto", example = "1")
            @PathVariable Integer id) {

        return ResponseEntity.ok(service.buscarPorId(id));
    }

    /**
     * Atualiza os dados de um produto.
     *
     * @param id identificador do produto
     * @param dto novos dados do produto
     * @return produto atualizado
     */
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar produto",
            description = "Atualiza os dados de um produto existente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Produto atualizado"),
            @ApiResponse(responseCode = "404", description = "Produto não encontrado"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos")
    })
    public ResponseEntity<ProdutoResponseDTO> atualizar(
            @PathVariable Integer id,
            @Valid @RequestBody ProdutoRequestDTO dto) {

        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    /**
     * Exclui um produto.
     *
     * @param id identificador do produto
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir produto")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Produto excluído"),
            @ApiResponse(responseCode = "404", description = "Produto não encontrado")
    })
    public ResponseEntity<Void> excluir(@PathVariable Integer id) {

        service.excluir(id);

        return ResponseEntity.noContent().build();
    }

    /**
     * Consulta um produto pelo número de série.
     *
     * @param numeroSerie número de série informado na consulta
     * @return produto encontrado
     */
    @GetMapping("/numero-serie")
    @Operation(
            summary = "Buscar produto por número de série",
            description = "Localiza um produto utilizando seu número de série"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Produto encontrado"),
            @ApiResponse(responseCode = "404", description = "Produto não encontrado")
    })
    public ResponseEntity<ProdutoResponseDTO> buscarPorNumeroSerie(
            @Parameter(description = "Número de série do produto", example = "WEG001")
            @RequestParam String numeroSerie) {

        return ResponseEntity.ok(service.buscarPorNumeroSerie(numeroSerie));
    }
}
