
package br.com.mi81.gestao_documentacao.service;

import br.com.mi81.gestao_documentacao.dto.ProdutoRequestDTO;
import br.com.mi81.gestao_documentacao.dto.ProdutoResponseDTO;

import br.com.mi81.gestao_documentacao.entity.Produto;

import br.com.mi81.gestao_documentacao.enums.ErroApi;
import br.com.mi81.gestao_documentacao.exception.ApiException;

import br.com.mi81.gestao_documentacao.mapper.ProdutoMapper;

import br.com.mi81.gestao_documentacao.repository.ProdutoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProdutoService {

    private final ProdutoRepository repository;
    private final ProdutoMapper mapper;

    public ProdutoService(
            ProdutoRepository repository,
            ProdutoMapper mapper) {

        this.repository = repository;
        this.mapper = mapper;
    }

    /**
     * Cadastra um novo produto.
     *
     * @param dto dados do produto
     * @return produto cadastrado
     * @throws ApiException caso o número de série já exista
     */
    public ProdutoResponseDTO cadastrar(ProdutoRequestDTO dto) {

        if (repository.existsByNumeroSerie(dto.numeroSerie())) {
            throw new ApiException(ErroApi.NUMERO_SERIE_DUPLICADO);
        }

        Produto produto = mapper.toEntity(dto);

        Produto salvo = repository.save(produto);

        return mapper.toResponseDTO(salvo);
    }

    /**
     * Lista todos os produtos cadastrados.
     *
     * @return lista de produtos
     */
    @Transactional(readOnly = true)
    public List<ProdutoResponseDTO> listarTodos() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    /**
     * Busca um produto pelo identificador.
     *
     * @param id identificador do produto
     * @return produto encontrado
     * @throws ApiException caso o produto não exista
     */
    @Transactional(readOnly = true)
    public ProdutoResponseDTO buscarPorId(Integer id) {

        Produto produto = repository.findById(id)
                .orElseThrow(() -> new ApiException(
                        ErroApi.PRODUTO_NAO_ENCONTRADO));

        return mapper.toResponseDTO(produto);
    }

    /**
     * Busca um produto pelo número de série.
     *
     * @param numeroSerie número de série do produto
     * @return produto encontrado
     * @throws ApiException caso o produto não exista
     */
    @Transactional(readOnly = true)
    public ProdutoResponseDTO buscarPorNumeroSerie(
            String numeroSerie) {

        Produto produto = repository.findByNumeroSerie(numeroSerie)
                .orElseThrow(() -> new ApiException(
                        ErroApi.PRODUTO_NAO_ENCONTRADO));

        return mapper.toResponseDTO(produto);
    }

    /**
     * Atualiza os dados de um produto.
     *
     * @param id identificador do produto
     * @param dto novos dados do produto
     * @return produto atualizado
     * @throws ApiException caso o produto não exista
     * ou o número de série já pertença a outro produto
     */
    public ProdutoResponseDTO atualizar(
            Integer id, ProdutoRequestDTO dto) {

        Produto produto = repository.findById(id)
                .orElseThrow(() -> new ApiException(
                        ErroApi.PRODUTO_NAO_ENCONTRADO));

        if (repository.existsByNumeroSerieAndIdNot(
                dto.numeroSerie(), id)) {

            throw new ApiException(
                    ErroApi.NUMERO_SERIE_DUPLICADO);
        }

        produto.setNumeroSerie(dto.numeroSerie());
        produto.setModelo(dto.modelo());
        produto.setLinhaProducao(dto.linhaProducao());
        produto.setDataFabricacao(dto.dataFabricacao());

        Produto atualizado = repository.save(produto);

        return mapper.toResponseDTO(atualizado);
    }

    /**
     * Exclui um produto e seus registros associados.
     *
     * @param id identificador do produto
     * @throws ApiException caso o produto não exista
     */
    public void excluir(Integer id) {

        Produto produto = repository.findById(id)
                .orElseThrow(() -> new ApiException(
                        ErroApi.PRODUTO_NAO_ENCONTRADO));

        repository.delete(produto);
    }
}
