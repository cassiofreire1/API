package com.cefet.ds_guia12.dto;

import com.cefet.ds_guia12.entity.Pessoa;

public class PessoaDTO {

    private Long id;
    private String nome;
    private String cpf;
    private String email;
    private String cidade;

    public PessoaDTO() {
    }

    public PessoaDTO(Pessoa pessoa) {
        this.id = pessoa.getId();
        this.nome = pessoa.getNome();
        this.cpf = pessoa.getCpf();
        this.email = pessoa.getEmail();
        this.cidade = pessoa.getCidade();
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getEmail() {
        return email;
    }

    public String getCidade() {
        return cidade;
    }
}
