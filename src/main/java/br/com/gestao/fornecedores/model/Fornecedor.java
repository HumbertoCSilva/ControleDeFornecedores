package br.com.gestao.fornecedores.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name="fornecedor")
public class Fornecedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String nome;

    @Column
    private String telefone;

    @Column(unique = true)
    private String email;

    @Column(name = "pedido_minimo")
    private double pedidoMinimo;

    @Column(name="data_entrega_descritivo")
    private String dataEntregaDescritivo;

    @ManyToOne
    @JoinColumn(name="categoria_id")
    private Categoria categoria;

    @OneToMany(mappedBy= "fornecedor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Produto> produtos;

    // --- CONSTRUTORES ---

    /**
     * Construtor padrão exigido pelo JPA.
     */
    public Fornecedor() {
    }

    /**
     * Construtor para facilitar a criação de novos fornecedores.
     */
    public Fornecedor(String nome, String telefone, String email, double pedidoMinimo, String dataEntregaDescritivo, Categoria categoria) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.pedidoMinimo = pedidoMinimo;
        this.dataEntregaDescritivo = dataEntregaDescritivo;
        this.categoria = categoria;
    }

    /**
     * Método que garante a formatação correta de um numero de whatsapp
     * para encaminhar ao contato para pedidos
     * @return
     */
    public String getNumeroWhatsapp() {
        if(this.telefone == null || this.telefone.isBlank()) {
            return "";
        }
        // remove tudo que não for número
        String onlyDigits = this.telefone.replaceAll("[^0-9]", "");
        // Se o número já tiver o código do país, retorna direto
        if(onlyDigits.length() > 11) {
            return onlyDigits;
        }
        // Adiciona o código do país (55 para o Brasil)
        return "55" + onlyDigits;
    }


    // Getters

    public long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    public double getPedidoMinimo() {
        return pedidoMinimo;
    }

    public String getDataEntregaDescritivo() {
        return dataEntregaDescritivo;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }


    // Setters


    public void setId(long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPedidoMinimo(double pedidoMinimo) {}

    public void setDataEntregaDescritivo(String dataEntregaDescritivo) {
        this.dataEntregaDescritivo = dataEntregaDescritivo;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos;
    }
}

