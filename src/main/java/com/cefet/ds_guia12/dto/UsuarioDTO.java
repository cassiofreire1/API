package com.cefet.ds_guia12.dto;

import com.cefet.ds_guia12.entity.NivelAcesso;
import com.cefet.ds_guia12.entity.Usuario;
import com.fasterxml.jackson.annotation.JsonProperty;

public class UsuarioDTO {
    private Long id;
    private String login;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String senha;
    private NivelAcesso nivelAcesso;
    private Long pessoaId; 

    public UsuarioDTO() {}
    
    public UsuarioDTO(Usuario usuario) {
        this.id = usuario.getId();
        this.login = usuario.getLogin();
        this.senha = usuario.getSenha();
        this.nivelAcesso = usuario.getNivelAcesso();
        this.pessoaId = usuario.getPessoa().getId(); 
    }

   
    public Long getId() { return id; }
    public String getLogin() { return login; }
    public String getSenha() { return senha; }
    public NivelAcesso getNivelAcesso() { return nivelAcesso; }
    public Long getPessoaId() { return pessoaId; }
}