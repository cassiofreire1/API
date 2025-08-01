package com.cefet.ds_guia12.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.cefet.ds_guia12.dto.UsuarioCadastroDTO;
import com.cefet.ds_guia12.dto.UsuarioDTO;
import com.cefet.ds_guia12.entity.NivelAcesso;
import com.cefet.ds_guia12.entity.Pessoa;
import com.cefet.ds_guia12.entity.Usuario;
import com.cefet.ds_guia12.repositories.PessoaRepository;
import com.cefet.ds_guia12.repositories.UsuarioRepository;
import com.cefet.ds_guia12.security.UsuarioDetails;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private PessoaRepository pessoaRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public UsuarioDTO cadastroCompleto(UsuarioCadastroDTO dto) {
        if (usuarioRepository.existsByLogin(dto.getLogin())) {
            throw new IllegalArgumentException("Login já está em uso");
        }

        if (pessoaRepository.existsByCpfOrEmail(dto.getCpf(), dto.getEmail())) {
            throw new IllegalArgumentException("CPF ou Email já cadastrados");
        }

        Pessoa pessoa = new Pessoa();
        pessoa.setNome(dto.getNome());
        pessoa.setCpf(dto.getCpf());
        pessoa.setEmail(dto.getEmail());
        pessoa.setCidade(dto.getCidade());
        Pessoa pessoaSalva = pessoaRepository.save(pessoa);

        Usuario usuario = new Usuario();
        usuario.setLogin(dto.getLogin());
        usuario.setSenha(passwordEncoder.encode(dto.getSenha()));
        usuario.setNivelAcesso(dto.getNivelAcesso() != null ? dto.getNivelAcesso() : NivelAcesso.CLIENTE);
        usuario.setPessoa(pessoaSalva);

        Usuario usuarioSalvo = usuarioRepository.save(usuario);
        return new UsuarioDTO(usuarioSalvo);
    }

    public List<UsuarioDTO> findAll() {
        return usuarioRepository.findAll()
            .stream()
            .map(UsuarioDTO::new)
            .collect(Collectors.toList());
    }

    public UsuarioDTO findById(Long id) {
        UsuarioDetails usuarioDetails = (UsuarioDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        
        if (!usuarioDetails.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMINISTRADOR")) &&
            !usuarioDetails.getUsuario().getId().equals(id)) {
            throw new SecurityException("Acesso negado: você só pode visualizar seu próprio usuário");
        }
        
        return usuarioRepository.findById(id)
            .map(UsuarioDTO::new)
            .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));
    }

    @Transactional
    public UsuarioDTO update(Long id, UsuarioDTO dto) {
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));

        if (!usuario.getLogin().equals(dto.getLogin())) {
            throw new IllegalArgumentException("Não é permitido alterar o login");
        }

        usuario.setSenha(passwordEncoder.encode(dto.getSenha()));
        usuario.setNivelAcesso(dto.getNivelAcesso());

        Usuario atualizado = usuarioRepository.save(usuario);
        return new UsuarioDTO(atualizado);
    }

    @Transactional
    public void delete(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new EntityNotFoundException("Usuário não encontrado");
        }
        usuarioRepository.deleteById(id);
    }

    public boolean existsByLogin(String login) {
        return usuarioRepository.existsByLogin(login);
    }

    public Optional<Usuario> findByLogin(String login) {
        return usuarioRepository.findByLogin(login);
    }

    // Método para criar o admin padrão se não existir
    @Transactional
    public void criarAdminPadraoSeNecessario() {
        if (!usuarioRepository.existsByLogin("adm")) {
            UsuarioCadastroDTO admin = new UsuarioCadastroDTO();
            admin.setLogin("adm");
            admin.setSenha("adm");
            admin.setNome("Admin Master");
            admin.setCpf("42345678908");
            admin.setEmail("adm81in2@lo2ja.com");
            admin.setCidade("São Paulo");
            admin.setNivelAcesso(NivelAcesso.ADMINISTRADOR);
            
            this.cadastroCompleto(admin);
        }
    }
}