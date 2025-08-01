package com.cefet.ds_guia12.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.cefet.ds_guia12.dto.ItemDTO;
import com.cefet.ds_guia12.dto.PedidoComItensDTO;
import com.cefet.ds_guia12.dto.PedidoDTO;
import com.cefet.ds_guia12.services.ItemService;
import com.cefet.ds_guia12.services.PedidoService;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @Autowired
    private ItemService itemService;

    @PostMapping
    public ResponseEntity<PedidoDTO> criarPedido(@RequestBody PedidoDTO dto) {
        PedidoDTO novoPedido = pedidoService.criarPedido(dto);
        return ResponseEntity.status(201).body(novoPedido);
    }

    @PostMapping("/com-itens")
    public ResponseEntity<PedidoDTO> criarPedidoComItens(@RequestBody PedidoComItensDTO dto) {
        PedidoDTO novoPedido = pedidoService.criarPedidoComItens(dto);
        return ResponseEntity.status(201).body(novoPedido);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoDTO> buscarPorId(@PathVariable Long id) {
        PedidoDTO pedido = pedidoService.buscarPorId(id);
        return ResponseEntity.ok(pedido);
    }

    @GetMapping
    public ResponseEntity<List<PedidoDTO>> listarTodos() {
        List<PedidoDTO> pedidos = pedidoService.listarTodos();
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/me")
    public ResponseEntity<List<PedidoDTO>> listarMeusPedidos() {
        List<PedidoDTO> pedidos = pedidoService.listarPedidosDoUsuarioLogado();
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/pessoa/{pessoaId}")
    public ResponseEntity<List<PedidoDTO>> listarPorPessoaId(@PathVariable Long pessoaId) {
        List<PedidoDTO> pedidos = pedidoService.listarPorPessoaId(pessoaId);
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/{id}/total")
    public ResponseEntity<Double> calcularTotal(@PathVariable Long id) {
        Double total = pedidoService.calcularTotalPedido(id);
        return ResponseEntity.ok(total);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PedidoDTO> atualizarPedido(@PathVariable Long id, @RequestBody PedidoDTO dto) {
        PedidoDTO pedidoAtualizado = pedidoService.atualizarPedido(id, dto);
        return ResponseEntity.ok(pedidoAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerPedido(@PathVariable Long id) {
        pedidoService.removerPedido(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/itens")
    public ResponseEntity<List<ItemDTO>> buscarItensPorPedidoId(@PathVariable Long id) {
        List<ItemDTO> itens = itemService.findByPedidoId(id);
        return ResponseEntity.ok(itens);
    }
}