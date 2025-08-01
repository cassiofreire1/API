package com.cefet.ds_guia12.dto;

import com.cefet.ds_guia12.entity.Pedido;
import com.cefet.ds_guia12.entity.TipoPagamento;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class PedidoDTO {
    private Long id;
    private LocalDate data;
    private LocalDate dataEntrega;
    private double valorTotal;
    private TipoPagamento formaPagamento;
    private Long pessoaId;
    private List<ItemDTO> itens;

    public PedidoDTO() {
    }

    public PedidoDTO(Pedido pedido) {
        this.id = pedido.getId();
        this.data = pedido.getData();
        this.dataEntrega = pedido.getDataEntrega();
        this.valorTotal = pedido.getValorTotal();
        this.formaPagamento = pedido.getFormaPagamento();
        this.pessoaId = pedido.getPessoa().getId();
        this.itens = pedido.getItens().stream()
                .map(ItemDTO::new)
                .collect(Collectors.toList());
    }

    // Getters e Setters para todos os campos
    public Long getId() { return id; }
    public LocalDate getData() { return data; }
    public LocalDate getDataEntrega() { return dataEntrega; }
    public double getValorTotal() { return valorTotal; }
    public TipoPagamento getFormaPagamento() { return formaPagamento; }
    public Long getPessoaId() { return pessoaId; }
    public List<ItemDTO> getItens() { return itens; }
    
    public void setId(Long id) { this.id = id; }
    public void setData(LocalDate data) { this.data = data; }
    public void setDataEntrega(LocalDate dataEntrega) { this.dataEntrega = dataEntrega; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }
    public void setFormaPagamento(TipoPagamento formaPagamento) { this.formaPagamento = formaPagamento; }
    public void setPessoaId(Long pessoaId) { this.pessoaId = pessoaId; }
    public void setItens(List<ItemDTO> itens) { this.itens = itens; }
}