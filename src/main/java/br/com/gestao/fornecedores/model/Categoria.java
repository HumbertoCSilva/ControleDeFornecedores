package br.com.gestao.fornecedores.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name="categorias")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, unique = true)
    private String nome;

    @Column
    private String descricao;

    @OneToMany(mappedBy = "categoria")
    private List<Fornecedor> fornecedores;

    // Construtores

    /**
     * Construtor padrão exigido pelo JPA.
     */
    public Categoria() {
    }

    /**
     * Construtor para facilitar a criação de novas categorias.
     * @param nome O nome da categoria.
     * @param descricao A descrição da categoria.
     */
    public Categoria(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }


    //Getters
    public long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }



    public String getDescricao() {
        return descricao;
    }


    public List<Fornecedor> getFornecedores() {
        return fornecedores;
    }

    // Setters

    public void setId(long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setFornecedores(List<Fornecedor> fornecedores) {
        this.fornecedores = fornecedores;
    }
}