package com.cefet.ds_guia12.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cefet.ds_guia12.dto.ProdutoDTO;
import com.cefet.ds_guia12.entity.Produto;
import com.cefet.ds_guia12.repositories.ProdutoRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public List<ProdutoDTO> findAll() {
        List<Produto> lista = produtoRepository.findAll();
        return lista.stream().map(ProdutoDTO::new).toList();
    }

    public ProdutoDTO findById(Long id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado com ID: " + id));
        return new ProdutoDTO(produto);
    }

    public ProdutoDTO insert(ProdutoDTO dto) {
        Produto produto = new Produto();
        produto.setDescricao(dto.getDescricao());
        produto.setValor(dto.getValor());
        produto.setQuantMinima(dto.getQuantMinima());

        Produto salvo = produtoRepository.save(produto);
        return new ProdutoDTO(salvo);
    }

    public ProdutoDTO update(Long id, ProdutoDTO dto) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado com ID: " + id));

        produto.setDescricao(dto.getDescricao());
        produto.setValor(dto.getValor());
        produto.setQuantMinima(dto.getQuantMinima());

        Produto atualizado = produtoRepository.save(produto);
        return new ProdutoDTO(atualizado);
    }

    public void delete(Long id) {
        if (!produtoRepository.existsById(id)) {
            throw new EntityNotFoundException("Produto não encontrado com ID: " + id);
        }
        produtoRepository.deleteById(id);
    }

    public List<ProdutoDTO> searchByDescricao(String termo) {
        List<Produto> produtos = produtoRepository.searchByDescricao(termo);
        return produtos.stream().map(ProdutoDTO::new).toList();
    }
}