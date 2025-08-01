package com.cefet.ds_guia12.repositories;

import com.cefet.ds_guia12.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> {

    List<Item> findByPedidoId(Long pedidoId);

    @Query("SELECT i FROM Item i WHERE i.produto.id = :produtoId")
    List<Item> findByProdutoId(@Param("produtoId") Long produtoId);

    @Modifying
    @Query("DELETE FROM Item i WHERE i.pedido.id = :pedidoId")
    void deleteByPedidoId(@Param("pedidoId") Long pedidoId);

}
