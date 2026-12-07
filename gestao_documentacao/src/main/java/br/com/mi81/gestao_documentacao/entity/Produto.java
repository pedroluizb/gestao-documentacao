package br.com.mi81.gestao_documentacao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "produto")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "numero_serie", length = 50, nullable = false, unique = true)
    private String numeroSerie;

    @Column(length = 100, nullable = false)
    private String modelo;

    @Column(name = "linha_producao",length = 100, nullable = false)
    private String linhaProducao;

    @Column(name = "data_fabricacao", nullable = false)
    private LocalDate dataFabricacao;

    @OneToMany(mappedBy = "produto", cascade = CascadeType.ALL, orphanRemoval = true)
    Set<Certificado> certificados = new HashSet<>();

    @OneToMany(mappedBy = "produto", cascade = CascadeType.ALL, orphanRemoval = true)
    Set<DocumentoTecnico> documentosTecnicos = new HashSet<>();
}
