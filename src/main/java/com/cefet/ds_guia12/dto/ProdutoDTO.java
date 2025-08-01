package com.cefet.ds_guia12.dto;

import com.cefet.ds_guia12.entity.Produto;

public class ProdutoDTO {
    private Long id;
    private String descricao;
    private Double valor;
    private Integer quantMinima;

    public ProdutoDTO() {
    }

    public ProdutoDTO(Produto produto) {
        this.id = produto.getId();
        this.descricao = produto.getDescricao();
        this.valor = produto.getValor();
        this.quantMinima = produto.getQuantMinima();
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public Double getValor() {
        return valor;
    }

    public Integer getQuantMinima() {
        return quantMinima;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public void setQuantMinima(Integer quantMinima) {
        this.quantMinima = quantMinima;
    }
}

