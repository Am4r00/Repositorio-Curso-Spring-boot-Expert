package com.github.Am4r00.produtosApi.controller;

import com.github.Am4r00.produtosApi.model.Produto;
import com.github.Am4r00.produtosApi.repository.ProdutoRepository;
import lombok.var;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/Produtos")
public class ProdutoController {

    private ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @PostMapping("/salvar")
    public Produto salvar(@RequestBody Produto produto){
        System.out.println("Produto Recebido " + produto);

        produto.setId(UUID.randomUUID().toString());
        produtoRepository.save(produto);

        return produto;

    }

    @GetMapping("/obter/{id}")
    public Produto obterProduto(@PathVariable String id){
        // Primeiro jeito de se fazer
        // Optional<Produto> produto = produtoRepository.findById(id);
        // return produto.isPresent()? produto.get(): null;

        return produtoRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/deletar/{id}")
    public void deletar(@PathVariable String id){
        produtoRepository.deleteById(id);
    }

    @PutMapping("/atualizar/{id}")
    public void atualizar(@PathVariable String id, @RequestBody Produto produto){
        produto.setId(id);
        produtoRepository.save(produto);
    }

    @GetMapping
    public List<Produto> acharPorNome(@RequestParam String nome){
       return produtoRepository.findByNome(nome);
    }
}
