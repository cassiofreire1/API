package com.cefet.ds_guia12.dto;

import com.cefet.ds_guia12.entity.Item;

public class ItemDTO {
    private Long id;
    private Integer quantidade;
    private Double valorUnitario;
    private Long pedidoId;
    private Long produtoId;

    public ItemDTO() {}

    public ItemDTO(Item item) {
        this.id = item.getId();
        this.quantidade = item.getQuantidade();
        this.valorUnitario = item.getProduto().getValor();
        this.pedidoId = item.getPedido().getId();
        this.produtoId = item.getProduto().getId();
    }

    // Getters
    public Long getId() { return id; }
    public Integer getQuantidade() { return quantidade; }
    public Double getValorUnitario() { return valorUnitario; }
    public Long getPedidoId() { return pedidoId; }
    public Long getProdutoId() { return produtoId; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
    public void setValorUnitario(Double valorUnitario) { this.valorUnitario = valorUnitario; }
    public void setPedidoId(Long pedidoId) { this.pedidoId = pedidoId; }
    public void setProdutoId(Long produtoId) { this.produtoId = produtoId; }
}
