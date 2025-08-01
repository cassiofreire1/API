package com.cefet.ds_guia12.dto;

import com.cefet.ds_guia12.entity.Item;

public class ItemPedidoDTO {
    private Long produtoId;
    private Integer quantidade;

    // Construtor padrão
    public ItemPedidoDTO() {
    }

    // Construtor que recebe um Item
    public ItemPedidoDTO(Item item) {
        this.produtoId = item.getProduto().getId();
        this.quantidade = item.getQuantidade();
    }

    // Getters e Setters
    public Long getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Long produtoId) {
        this.produtoId = produtoId;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
}