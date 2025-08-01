package com.cefet.ds_guia12.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.cefet.ds_guia12.dto.ItemDTO;
import com.cefet.ds_guia12.entity.Item;
import com.cefet.ds_guia12.entity.Pedido;
import com.cefet.ds_guia12.entity.Produto;
import com.cefet.ds_guia12.repositories.ItemRepository;
import com.cefet.ds_guia12.repositories.PedidoRepository;
import com.cefet.ds_guia12.repositories.ProdutoRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;
    
    @Autowired
    private PedidoRepository pedidoRepository;
    
    @Autowired
    private ProdutoRepository produtoRepository;

   @Transactional
public ItemDTO insert(ItemDTO dto) {
    // 1. Validações iniciais
    Produto produto = produtoRepository.findById(dto.getProdutoId())
        .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado com ID: " + dto.getProdutoId()));
    
    Pedido pedido = pedidoRepository.findById(dto.getPedidoId())
        .orElseThrow(() -> new EntityNotFoundException("Pedido não encontrado com ID: " + dto.getPedidoId()));

    // 2. Validação de quantidade mínima
    if (dto.getQuantidade() < produto.getQuantMinima()) {
        throw new IllegalArgumentException(
            "Quantidade " + dto.getQuantidade() + 
            " menor que a mínima permitida: " + produto.getQuantMinima()
        );
    }

    // 3. Cria e salva o item
    Item item = new Item();
    item.setQuantidade(dto.getQuantidade());
    item.setProduto(produto);
    item.setPedido(pedido);
    Item savedItem = itemRepository.save(item);

    // 4. Atualiza o valor total do pedido (novo)
    atualizarValorPedido(pedido);

    // 5. Retorna o DTO com valor unitário auto-calculado
    return new ItemDTO(savedItem);
}

// Método auxiliar para atualizar o valor total do pedido
private void atualizarValorPedido(Pedido pedido) {
    Double novoTotal = pedido.getItens().stream()
        .mapToDouble(item -> item.getQuantidade() * item.getProduto().getValor())
        .sum();
    
    pedido.setValorTotal(novoTotal);
    pedidoRepository.save(pedido);
}

    public ItemDTO findById(Long id) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Item não encontrado com ID: " + id));
        return new ItemDTO(item);
    }

    public List<ItemDTO> findByPedidoId(Long pedidoId) {
        return itemRepository.findByPedidoId(pedidoId)
                .stream()
                .map(ItemDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional
    public void delete(Long id) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Item não encontrado com ID: " + id));
        itemRepository.delete(item);
    }

    @Transactional
    public void deleteByPedidoId(Long pedidoId) {
        itemRepository.deleteByPedidoId(pedidoId);
    }

       public List<ItemDTO> findAll() {
        return itemRepository.findAll()
                .stream()
                .map(ItemDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional
    public ItemDTO update(Long id, ItemDTO dto) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Item não encontrado com ID: " + id));

        Produto produto = produtoRepository.findById(dto.getProdutoId())
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado"));

        if (dto.getQuantidade() < produto.getQuantMinima()) {
            throw new IllegalArgumentException("Quantidade menor que a mínima permitida");
        }

        item.setQuantidade(dto.getQuantidade());
        item.setProduto(produto);

        Item updatedItem = itemRepository.save(item);
        return new ItemDTO(updatedItem);
    }

   // Adicione este método na classe ItemService
@Transactional
public ItemDTO adicionarItemAoPedido(Long pedidoId, Long produtoId, Integer quantidade) {
    ItemDTO dto = new ItemDTO();
    dto.setPedidoId(pedidoId);
    dto.setProdutoId(produtoId);
    dto.setQuantidade(quantidade);
    return insert(dto);
}

}