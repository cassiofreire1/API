package com.cefet.ds_guia12.repositories;

import com.cefet.ds_guia12.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    @Query("SELECT p FROM Produto p WHERE p.valor <= :precoMaximo")
    List<Produto> findByPrecoMaximo(@Param("precoMaximo") Double precoMaximo);

    @Query("SELECT p FROM Produto p WHERE LOWER(p.descricao) LIKE LOWER(CONCAT('%', :termo, '%'))")
    List<Produto> searchByDescricao(@Param("termo") String termo);
}