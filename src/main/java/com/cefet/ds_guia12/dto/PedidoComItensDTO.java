package com.cefet.ds_guia12.dto;

import com.cefet.ds_guia12.entity.Pedido;
import com.cefet.ds_guia12.entity.TipoPagamento;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class PedidoComItensDTO {
    private LocalDate dataEntrega;
    private TipoPagamento formaPagamento;
    private Long pessoaId;
    private List<ItemPedidoDTO> itens;

    // Construtor padrão
    public PedidoComItensDTO() {
    }

    // Construtor que recebe um Pedido
    public PedidoComItensDTO(Pedido pedido) {
        this.dataEntrega = pedido.getDataEntrega();
        this.formaPagamento = pedido.getFormaPagamento();
        this.pessoaId = pedido.getPessoa().getId();
        this.itens = pedido.getItens().stream()
                .map(ItemPedidoDTO::new)
                .collect(Collectors.toList());
    }

    // Getters e Setters
    public LocalDate getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(LocalDate dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    public TipoPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(TipoPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public Long getPessoaId() {
        return pessoaId;
    }

    public void setPessoaId(Long pessoaId) {
        this.pessoaId = pessoaId;
    }

    public List<ItemPedidoDTO> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedidoDTO> itens) {
        this.itens = itens;
    }
}