package com.cefet.ds_guia12.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.cefet.ds_guia12.dto.PedidoComItensDTO;
import com.cefet.ds_guia12.dto.PedidoDTO;
import com.cefet.ds_guia12.dto.ItemPedidoDTO;
import com.cefet.ds_guia12.entity.Item;
import com.cefet.ds_guia12.entity.Pedido;
import com.cefet.ds_guia12.entity.Pessoa;
import com.cefet.ds_guia12.entity.Produto;
import com.cefet.ds_guia12.repositories.ItemRepository;
import com.cefet.ds_guia12.repositories.PedidoRepository;
import com.cefet.ds_guia12.repositories.PessoaRepository;
import com.cefet.ds_guia12.repositories.ProdutoRepository;
import com.cefet.ds_guia12.security.UsuarioDetails;
import jakarta.persistence.EntityNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PedidoService {
    
    @Autowired
    private ItemRepository itemRepository;
    
    @Autowired
    private PedidoRepository pedidoRepository;
    
    @Autowired
    private PessoaRepository pessoaRepository;
    
    @Autowired
    private ItemService itemService;

    @Autowired
    private ProdutoRepository produtoRepository;

    public Double calcularTotalPedido(Long pedidoId) {
        Pedido pedido = getPedidoComPermissao(pedidoId);
        return pedido.getItens().stream()
                .mapToDouble(item -> item.getQuantidade() * item.getProduto().getValor())
                .sum();
    }

    @Transactional
    public PedidoDTO criarPedido(PedidoDTO dto) {
        Pessoa pessoa = pessoaRepository.findById(dto.getPessoaId())
                .orElseThrow(() -> new EntityNotFoundException("Pessoa não encontrada com ID: " + dto.getPessoaId()));

        verificarPermissaoUsuario(pessoa.getId());

        Pedido pedido = new Pedido();
        pedido.setData(dto.getData() != null ? dto.getData() : LocalDate.now());
        pedido.setDataEntrega(dto.getDataEntrega());
        pedido.setFormaPagamento(dto.getFormaPagamento());
        pedido.setPessoa(pessoa);
        pedido.setValorTotal(0.0);

        Pedido savedPedido = pedidoRepository.save(pedido);
        return new PedidoDTO(savedPedido);
    }

    @Transactional
    public PedidoDTO criarPedidoComItens(PedidoComItensDTO dto) {
        Pessoa pessoa = pessoaRepository.findById(dto.getPessoaId())
                .orElseThrow(() -> new EntityNotFoundException("Pessoa não encontrada com ID: " + dto.getPessoaId()));
        
        verificarPermissaoUsuario(pessoa.getId());

        Pedido pedido = new Pedido();
        pedido.setData(LocalDate.now());
        pedido.setDataEntrega(dto.getDataEntrega());
        pedido.setFormaPagamento(dto.getFormaPagamento());
        pedido.setPessoa(pessoa);
        pedido.setValorTotal(0.0);

        Pedido savedPedido = pedidoRepository.save(pedido);
        
        double valorTotal = 0.0;
        List<Item> itensSalvos = new ArrayList<>();

        for (ItemPedidoDTO itemDto : dto.getItens()) {
            Produto produto = produtoRepository.findById(itemDto.getProdutoId())
                    .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado com ID: " + itemDto.getProdutoId()));

            Item item = new Item();
            item.setQuantidade(itemDto.getQuantidade());
            item.setProduto(produto);
            item.setPedido(savedPedido);
            
            Item itemSalvo = itemRepository.save(item);
            itensSalvos.add(itemSalvo);
            
            valorTotal += itemDto.getQuantidade() * produto.getValor();
        }

        savedPedido.setValorTotal(valorTotal);
        savedPedido.setItens(itensSalvos);
        Pedido pedidoAtualizado = pedidoRepository.save(savedPedido);

        return new PedidoDTO(pedidoAtualizado);
    }

    public PedidoDTO buscarPorId(Long id) {
        Pedido pedido = pedidoRepository.findByIdWithItens(id)
                .orElseThrow(() -> new EntityNotFoundException("Pedido não encontrado com ID: " + id));
        
        verificarPermissaoUsuario(pedido.getPessoa().getId());
        
        return new PedidoDTO(pedido);
    }

    public List<PedidoDTO> listarTodos() {
        UsuarioDetails usuarioDetails = (UsuarioDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        
        if (usuarioDetails.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMINISTRADOR"))) {
            return pedidoRepository.findAllWithItens()
                    .stream()
                    .map(PedidoDTO::new)
                    .collect(Collectors.toList());
        } else {
            Long pessoaId = usuarioDetails.getUsuario().getPessoa().getId();
            return pedidoRepository.findByPessoaId(pessoaId)
                    .stream()
                    .map(PedidoDTO::new)
                    .collect(Collectors.toList());
        }
    }

    public List<PedidoDTO> listarPedidosDoUsuarioLogado() {
        UsuarioDetails usuarioDetails = (UsuarioDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Long pessoaId = usuarioDetails.getUsuario().getPessoa().getId();
        return pedidoRepository.findByPessoaId(pessoaId)
                .stream()
                .map(PedidoDTO::new)
                .collect(Collectors.toList());
    }

    public List<PedidoDTO> listarPorPessoaId(Long pessoaId) {
        verificarPermissaoUsuario(pessoaId);
        return pedidoRepository.findByPessoaId(pessoaId)
                .stream()
                .map(PedidoDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional
    public PedidoDTO atualizarPedido(Long id, PedidoDTO dto) {
        Pedido pedido = getPedidoComPermissao(id);

        Pessoa pessoa = pessoaRepository.findById(dto.getPessoaId())
                .orElseThrow(() -> new EntityNotFoundException("Pessoa não encontrada com ID: " + dto.getPessoaId()));

        pedido.setData(dto.getData());
        pedido.setDataEntrega(dto.getDataEntrega());
        pedido.setFormaPagamento(dto.getFormaPagamento());
        pedido.setPessoa(pessoa);
        pedido.setValorTotal(calcularTotalPedido(id));

        Pedido updatedPedido = pedidoRepository.save(pedido);
        return new PedidoDTO(updatedPedido);
    }

    @Transactional
    public void removerPedido(Long id) {
        Pedido pedido = getPedidoComPermissao(id);
        itemService.deleteByPedidoId(id);
        pedidoRepository.delete(pedido);
    }

    private Pedido getPedidoComPermissao(Long pedidoId) {
        Pedido pedido = pedidoRepository.findByIdWithItens(pedidoId)
                .orElseThrow(() -> new EntityNotFoundException("Pedido não encontrado com ID: " + pedidoId));

        verificarPermissaoUsuario(pedido.getPessoa().getId());
        return pedido;
    }

    private void verificarPermissaoUsuario(Long pessoaId) {
        UsuarioDetails usuarioDetails = (UsuarioDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        
        if (!usuarioDetails.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMINISTRADOR")) &&
            !usuarioDetails.getUsuario().getPessoa().getId().equals(pessoaId)) {
            throw new SecurityException("Acesso negado: você não tem permissão para acessar este recurso");
        }
    }
}