package com.cefet.ds_guia12.repositories;

import com.cefet.ds_guia12.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    boolean existsByLogin(String login);
    
    Optional<Usuario> findByLogin(String login);
}