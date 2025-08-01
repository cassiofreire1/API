package com.cefet.ds_guia12.config;

import com.cefet.ds_guia12.dto.ProdutoDTO;
import com.cefet.ds_guia12.services.ProdutoService;
import com.cefet.ds_guia12.services.UsuarioService;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    private final UsuarioService usuarioService;
    private final ProdutoService produtoService;

    public DataInitializer(UsuarioService usuarioService, ProdutoService produtoService) {
        this.usuarioService = usuarioService;
        this.produtoService = produtoService;
    }

    @PostConstruct
    public void init() {
        usuarioService.criarAdminPadraoSeNecessario();
        criarProdutosIniciaisSeNecessario();
    }

    private void criarProdutosIniciaisSeNecessario() {
        if (produtoService.findAll().isEmpty()) {
            // Produto 1
            ProdutoDTO produto1 = new ProdutoDTO();
            produto1.setDescricao("Flor de Suspiro Recheada");
            produto1.setValor(6.70);
            produto1.setQuantMinima(1);
            produtoService.insert(produto1);

            // Produto 2
            ProdutoDTO produto2 = new ProdutoDTO();
            produto2.setDescricao("Bala de Coco Caseira Tradicional 1Kg");
            produto2.setValor(90.00);
            produto2.setQuantMinima(1);
            produtoService.insert(produto2);

            // Produto 3
            ProdutoDTO produto3 = new ProdutoDTO();
            produto3.setDescricao("Pirulito de Cristal Básico");
            produto3.setValor(9.50);
            produto3.setQuantMinima(1);
            produtoService.insert(produto3);
        }
    }
}