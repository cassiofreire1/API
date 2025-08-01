package com.cefet.ds_guia12.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "tb_pedido")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private LocalDate data;
    
    @Column(nullable = false)
    private Double valorTotal;
    
    @Column(nullable = false)
    private LocalDate dataEntrega;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoPagamento formaPagamento;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pessoa", nullable = false)
    private Pessoa pessoa;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Item> itens = new ArrayList<>();

    // Construtores
    public Pedido() {
        this.data = LocalDate.now();
        this.valorTotal = 0.0;
    }

    public Pedido(LocalDate dataEntrega, TipoPagamento formaPagamento, Pessoa pessoa) {
        this();
        this.dataEntrega = dataEntrega;
        this.formaPagamento = formaPagamento;
        this.pessoa = pessoa;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }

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

    public Pessoa getPessoa() {
        return pessoa;
    }

    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }

    public List<Item> getItens() {
        return itens;
    }

    public void setItens(List<Item> itens) {
        this.itens = itens;
    }

    // Métodos utilitários para manipulação de itens
    public void adicionarItem(Item item) {
        itens.add(item);
        item.setPedido(this);
        atualizarValorTotal();
    }

    public void removerItem(Item item) {
        itens.remove(item);
        item.setPedido(null);
        atualizarValorTotal();
    }

    public void atualizarValorTotal() {
        this.valorTotal = itens.stream()
                .mapToDouble(item -> item.getQuantidade() * item.getProduto().getValor())
                .sum();
    }

    // equals e hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pedido pedido = (Pedido) o;
        return Objects.equals(id, pedido.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // toString
    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id +
                ", data=" + data +
                ", valorTotal=" + valorTotal +
                ", dataEntrega=" + dataEntrega +
                ", formaPagamento=" + formaPagamento +
                '}';
    }
}