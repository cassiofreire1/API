package com.cefet.ds_guia12.repositories;

import com.cefet.ds_guia12.entity.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {

    Optional<Pessoa> findByCpf(String cpf);
    
    Optional<Pessoa> findByEmail(String email);
    
    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END " +
          "FROM Pessoa p WHERE p.cpf = :cpf OR p.email = :email")
    boolean existsByCpfOrEmail(@Param("cpf") String cpf, @Param("email") String email);
}