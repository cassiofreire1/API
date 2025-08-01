package com.cefet.ds_guia12.dto;

import com.cefet.ds_guia12.entity.NivelAcesso;
import com.cefet.ds_guia12.entity.Usuario;

public class UsuarioCompletoDTO {
    private Long id;
    private String login;
    private NivelAcesso nivelAcesso;
    private PessoaDTO pessoa;

    // Construtor que recebe Usuario
    public UsuarioCompletoDTO(Usuario usuario) {
        this.id = usuario.getId();
        this.login = usuario.getLogin();
        this.nivelAcesso = usuario.getNivelAcesso();
        this.pessoa = new PessoaDTO(usuario.getPessoa());
    }

    // Getters e Setters
    public Long getId() { return id; }
    public String getLogin() { return login; }
    public NivelAcesso getNivelAcesso() { return nivelAcesso; }
    public PessoaDTO getPessoa() { return pessoa; }
    
    // ... setters se necessário
}