package br.com.gestao.fornecedores.model;

import jakarta.persistence.*;

@Entity
@Table(name = "produtos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(name = "quantidade_volume")
    private String qtddVolume; // Ex: "1 un", "100g", "5L"

    @Column
    private double custo;

    @ManyToOne(fetch = FetchType.LAZY) // Muitos produtos para um fornecedor
    @JoinColumn(name = "fornecedor_id", nullable = false)
    private Fornecedor fornecedor;

    // Getters

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getQtddVolume() {
        return qtddVolume;
    }

    public double getCusto() {
        return custo;
    }

    public Fornecedor getFornecedor() {
        return fornecedor;
    }

    // --- CONSTRUTORES ---

    /**
     * Construtor padrão exigido pelo JPA.
     */
    public Produto() {
    }

    /**
     * Construtor para facilitar a criação de novos produtos.
     */
    public Produto(String nome, String qtddVolume, double custo, Fornecedor fornecedor) {
        this.nome = nome;
        this.qtddVolume = qtddVolume;
        this.custo = custo;
        this.fornecedor = fornecedor;
    }



    // Setters

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setQtddVolume(String qtddVolume) {
        this.qtddVolume = qtddVolume;
    }

    public void setCusto(double custo) {
        this.custo = custo;
    }

    public void setFornecedor(Fornecedor fornecedor) {
        this.fornecedor = fornecedor;
    }


    // Construtores


}