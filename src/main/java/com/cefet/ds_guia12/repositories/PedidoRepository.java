package com.cefet.ds_guia12.repositories;

import com.cefet.ds_guia12.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    @Query("SELECT DISTINCT p FROM Pedido p LEFT JOIN FETCH p.itens WHERE p.pessoa.id = :pessoaId")
    List<Pedido> findByPessoaId(@Param("pessoaId") Long pessoaId);

    @Query("SELECT DISTINCT p FROM Pedido p LEFT JOIN FETCH p.itens")
    List<Pedido> findAllWithItens();

    @Query("SELECT DISTINCT p FROM Pedido p LEFT JOIN FETCH p.itens WHERE p.id = :id")
    Optional<Pedido> findByIdWithItens(@Param("id") Long id);

    @Query("SELECT SUM(p.valorTotal) FROM Pedido p WHERE p.pessoa.id = :pessoaId")
    Double calcularTotalPorPessoa(@Param("pessoaId") Long pessoaId);
}