
package br.com.mi81.gestao_documentacao.service;

import br.com.mi81.gestao_documentacao.dto.DocumentoTecnicoRequestDTO;
import br.com.mi81.gestao_documentacao.dto.DocumentoTecnicoResponseDTO;

import br.com.mi81.gestao_documentacao.entity.DocumentoTecnico;
import br.com.mi81.gestao_documentacao.entity.Produto;

import br.com.mi81.gestao_documentacao.enums.ErroApi;
import br.com.mi81.gestao_documentacao.exception.ApiException;

import br.com.mi81.gestao_documentacao.mapper.DocumentoTecnicoMapper;

import br.com.mi81.gestao_documentacao.repository.DocumentoTecnicoRepository;
import br.com.mi81.gestao_documentacao.repository.ProdutoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class DocumentoTecnicoService {

    private final DocumentoTecnicoRepository repository;
    private final ProdutoRepository produtoRepository;
    private final DocumentoTecnicoMapper mapper;

    public DocumentoTecnicoService(
            DocumentoTecnicoRepository repository,
            ProdutoRepository produtoRepository,
            DocumentoTecnicoMapper mapper) {

        this.repository = repository;
        this.produtoRepository = produtoRepository;
        this.mapper = mapper;
    }

    /**
     * Cadastra um documento técnico vinculado a um produto.
     *
     * @param dto dados do documento técnico
     * @return documento cadastrado
     * @throws ApiException caso o produto não exista
     */
    public DocumentoTecnicoResponseDTO cadastrar(
            DocumentoTecnicoRequestDTO dto) {

        Produto produto = produtoRepository.findById(dto.produtoId())
                .orElseThrow(() -> new ApiException(
                        ErroApi.PRODUTO_NAO_ENCONTRADO));

        DocumentoTecnico documento = mapper.toEntity(dto, produto);

        DocumentoTecnico salvo = repository.save(documento);

        return mapper.toResponseDTO(salvo);
    }

    /**
     * Lista todos os documentos técnicos.
     *
     * @return lista de documentos técnicos
     */
    @Transactional(readOnly = true)
    public List<DocumentoTecnicoResponseDTO> listarTodos() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    /**
     * Busca um documento técnico pelo identificador.
     *
     * @param id identificador do documento
     * @return documento encontrado
     * @throws ApiException caso o documento não exista
     */
    @Transactional(readOnly = true)
    public DocumentoTecnicoResponseDTO buscarPorId(Integer id) {

        DocumentoTecnico documento = repository.findById(id)
                .orElseThrow(() -> new ApiException(
                        ErroApi.DOCUMENTO_NAO_ENCONTRADO));

        return mapper.toResponseDTO(documento);
    }

    /**
     * Atualiza um documento técnico.
     *
     * @param id identificador do documento
     * @param dto novos dados do documento
     * @return documento atualizado
     * @throws ApiException caso o documento ou produto não exista
     */
    public DocumentoTecnicoResponseDTO atualizar(
            Integer id, DocumentoTecnicoRequestDTO dto) {

        DocumentoTecnico documento = repository.findById(id)
                .orElseThrow(() -> new ApiException(
                        ErroApi.DOCUMENTO_NAO_ENCONTRADO));

        Produto produto = produtoRepository.findById(dto.produtoId())
                .orElseThrow(() -> new ApiException(
                        ErroApi.PRODUTO_NAO_ENCONTRADO));

        documento.setProduto(produto);
        documento.setTipo(dto.tipo());
        documento.setTitulo(dto.titulo());
        documento.setUrlArquivo(dto.urlArquivo());
        documento.setVersao(dto.versao());

        DocumentoTecnico atualizado = repository.save(documento);

        return mapper.toResponseDTO(atualizado);
    }

    /**
     * Exclui um documento técnico pelo identificador.
     *
     * @param id identificador do documento
     * @throws ApiException caso o documento não exista
     */
    public void excluir(Integer id) {

        DocumentoTecnico documento = repository.findById(id)
                .orElseThrow(() -> new ApiException(
                        ErroApi.DOCUMENTO_NAO_ENCONTRADO));

        repository.delete(documento);
    }
}
