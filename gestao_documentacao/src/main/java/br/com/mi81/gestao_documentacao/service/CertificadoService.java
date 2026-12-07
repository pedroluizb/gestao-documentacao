
package br.com.mi81.gestao_documentacao.service;

import br.com.mi81.gestao_documentacao.dto.CertificadoRequestDTO;
import br.com.mi81.gestao_documentacao.dto.CertificadoResponseDTO;

import br.com.mi81.gestao_documentacao.entity.Certificado;
import br.com.mi81.gestao_documentacao.entity.Produto;

import br.com.mi81.gestao_documentacao.enums.ErroApi;
import br.com.mi81.gestao_documentacao.exception.ApiException;

import br.com.mi81.gestao_documentacao.mapper.CertificadoMapper;

import br.com.mi81.gestao_documentacao.repository.CertificadoRepository;
import br.com.mi81.gestao_documentacao.repository.ProdutoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CertificadoService {

    private final CertificadoRepository repository;
    private final ProdutoRepository produtoRepository;
    private final CertificadoMapper mapper;

    public CertificadoService(
            CertificadoRepository repository,
            ProdutoRepository produtoRepository,
            CertificadoMapper mapper) {

        this.repository = repository;
        this.produtoRepository = produtoRepository;
        this.mapper = mapper;
    }

    /**
     * Cadastra um certificado vinculado a um produto.
     *
     * @param dto dados do certificado
     * @return certificado cadastrado
     * @throws ApiException caso o produto não exista
     * ou o número de emissão já esteja cadastrado
     */
    public CertificadoResponseDTO cadastrar(
            CertificadoRequestDTO dto) {

        Produto produto = produtoRepository.findById(dto.produtoId())
                .orElseThrow(() -> new ApiException(
                        ErroApi.PRODUTO_NAO_ENCONTRADO));

        if (repository.existsByNumeroEmissao(dto.numeroEmissao())) {
            throw new ApiException(
                    ErroApi.NUMERO_EMISSAO_DUPLICADO);
        }

        Certificado certificado = mapper.toEntity(dto, produto);

        Certificado salvo = repository.save(certificado);

        return mapper.toResponseDTO(salvo);
    }

    /**
     * Lista todos os certificados cadastrados.
     *
     * @return lista de certificados
     */
    @Transactional(readOnly = true)
    public List<CertificadoResponseDTO> listarTodos() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    /**
     * Busca um certificado pelo identificador.
     *
     * @param id identificador do certificado
     * @return certificado encontrado
     * @throws ApiException caso o certificado não exista
     */
    @Transactional(readOnly = true)
    public CertificadoResponseDTO buscarPorId(Integer id) {

        Certificado certificado = repository.findById(id)
                .orElseThrow(() -> new ApiException(
                        ErroApi.CERTIFICADO_NAO_ENCONTRADO));

        return mapper.toResponseDTO(certificado);
    }

    /**
     * Atualiza os dados de um certificado.
     *
     * @param id identificador do certificado
     * @param dto novos dados do certificado
     * @return certificado atualizado
     * @throws ApiException caso o certificado ou produto não exista,
     * ou o número de emissão já esteja em uso
     */
    public CertificadoResponseDTO atualizar(
            Integer id, CertificadoRequestDTO dto) {

        Certificado certificado = repository.findById(id)
                .orElseThrow(() -> new ApiException(
                        ErroApi.CERTIFICADO_NAO_ENCONTRADO));

        Produto produto = produtoRepository.findById(dto.produtoId())
                .orElseThrow(() -> new ApiException(
                        ErroApi.PRODUTO_NAO_ENCONTRADO));

        if (repository.existsByNumeroEmissaoAndIdNot(
                dto.numeroEmissao(), id)) {

            throw new ApiException(
                    ErroApi.NUMERO_EMISSAO_DUPLICADO);
        }

        certificado.setProduto(produto);
        certificado.setNumeroEmissao(dto.numeroEmissao());
        certificado.setOrgaoEmissor(dto.orgaoEmissor());
        certificado.setDataEmissao(dto.dataEmissao());
        certificado.setDataValidade(dto.dataValidade());

        Certificado atualizado = repository.save(certificado);

        return mapper.toResponseDTO(atualizado);
    }

    /**
     * Exclui um certificado pelo identificador.
     *
     * @param id identificador do certificado
     * @throws ApiException caso o certificado não exista
     */
    public void excluir(Integer id) {

        Certificado certificado = repository.findById(id)
                .orElseThrow(() -> new ApiException(
                        ErroApi.CERTIFICADO_NAO_ENCONTRADO));

        repository.delete(certificado);
    }
}
