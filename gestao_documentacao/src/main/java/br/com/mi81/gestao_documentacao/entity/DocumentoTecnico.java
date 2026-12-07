package br.com.mi81.gestao_documentacao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "documento_tecnico")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DocumentoTecnico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produto_id", nullable = false)
    private Produto produto;

    @Column(nullable = false,length = 30)
    private String tipo;

    @Column(nullable = false, length = 150)
    private String titulo;

    @Column(name = "url_arquivo", nullable = false)
    private String urlArquivo;

    @Column(nullable = false, length = 20)
    private String versao;
}
