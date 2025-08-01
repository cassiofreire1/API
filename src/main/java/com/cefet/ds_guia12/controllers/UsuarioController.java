package com.cefet.ds_guia12.controllers;

import org.hibernate.Hibernate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import com.cefet.ds_guia12.dto.UsuarioCadastroDTO;
import com.cefet.ds_guia12.dto.UsuarioCompletoDTO;
import com.cefet.ds_guia12.dto.UsuarioDTO;
import com.cefet.ds_guia12.entity.Pessoa;
import com.cefet.ds_guia12.entity.Usuario;
import com.cefet.ds_guia12.repositories.UsuarioRepository;
import com.cefet.ds_guia12.security.UsuarioDetails;
import com.cefet.ds_guia12.services.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@Tag(name = "Usuários", description = "Gerenciamento de usuários")
public class UsuarioController {
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/cadastro")
    @Operation(summary = "Cadastro completo de usuário com dados pessoais")
    @ApiResponse(responseCode = "201", description = "Usuário criado com sucesso")
    @ApiResponse(responseCode = "400", description = "Dados inválidos ou já existentes")
    public ResponseEntity<UsuarioDTO> cadastrar(@RequestBody UsuarioCadastroDTO dto) {
        UsuarioDTO usuarioCriado = usuarioService.cadastroCompleto(dto);
        return ResponseEntity.status(201).body(usuarioCriado);
    }

    @GetMapping("/me")
    @Operation(summary = "Obter informações do usuário logado")
    public ResponseEntity<UsuarioDTO> getUsuarioLogado() {
        UsuarioDetails usuarioDetails = (UsuarioDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        UsuarioDTO usuario = usuarioService.findById(usuarioDetails.getUsuario().getId());
        return ResponseEntity.ok(usuario);
    }

    @GetMapping
    @Operation(summary = "Listar todos os usuários (apenas ADMIN)")
    public ResponseEntity<List<UsuarioDTO>> findAll() {
        UsuarioDetails usuarioDetails = (UsuarioDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (!usuarioDetails.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMINISTRADOR"))) {
            throw new SecurityException("Acesso negado: apenas administradores podem listar todos os usuários");
        }
        List<UsuarioDTO> usuarios = usuarioService.findAll();
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar usuário por ID (apenas ADMIN ou próprio usuário)")
    public ResponseEntity<UsuarioDTO> findById(@PathVariable Long id) {
        UsuarioDTO usuario = usuarioService.findById(id);
        return ResponseEntity.ok(usuario);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar usuário")
    public ResponseEntity<UsuarioDTO> update(@PathVariable Long id, @RequestBody UsuarioDTO dto) {
        UsuarioDTO usuarioAtualizado = usuarioService.update(id, dto);
        return ResponseEntity.ok(usuarioAtualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar usuário")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        usuarioService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/existe")
    @Operation(summary = "Verificar se login existe")
    public ResponseEntity<Boolean> existsByLogin(@RequestParam String login) {
        boolean existe = usuarioService.existsByLogin(login);
        return ResponseEntity.ok(existe);
    }

    @GetMapping("/{id}/completo")
@Operation(summary = "Buscar usuário com dados completos")
public ResponseEntity<UsuarioCompletoDTO> findUsuarioCompleto(@PathVariable Long id) {
    Usuario usuario = usuarioRepository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));
    
    // Carrega os dados da pessoa se for LAZY
    Pessoa pessoa = usuario.getPessoa();
    if (pessoa != null) {
        Hibernate.initialize(pessoa); // Força o carregamento se for LAZY
    }
    
    return ResponseEntity.ok(new UsuarioCompletoDTO(usuario));
}
}