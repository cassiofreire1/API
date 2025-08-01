package com.cefet.ds_guia12.entity;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "tb_produto")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String descricao;
    
    @Column(nullable = false)
    private Double valor;
    
    @Column(name = "quant_minima", nullable = false)
    private Integer quantMinima;

    // Construtores
    public Produto() {
    }

    public Produto(String descricao, Double valor, Integer quantMinima) {
        this.descricao = descricao;
        this.valor = valor;
        this.quantMinima = quantMinima;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public Integer getQuantMinima() {
        return quantMinima;
    }

    public void setQuantMinima(Integer quantMinima) {
        this.quantMinima = quantMinima;
    }

    // equals e hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Produto produto = (Produto) o;
        return Objects.equals(id, produto.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // toString
    @Override
    public String toString() {
        return "Produto{" +
                "id=" + id +
                ", descricao='" + descricao + '\'' +
                ", valor=" + valor +
                ", quantMinima=" + quantMinima +
                '}';
    }
}