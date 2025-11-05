package org.example.services;

import org.example.models.Produto;
import org.example.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    @Autowired // Injeção de dependência: O Spring nos dá o repository
    private ProdutoRepository produtoRepository;

    // Método para Listar todos [cite: 7]
    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    // Método para Salvar (Cadastrar [cite: 8] e Editar [cite: 9])
    public Produto salvar(Produto produto) {
        return produtoRepository.save(produto);
    }

    // Método para buscar por ID
    public Produto buscarPorId(Long id) {
        Optional<Produto> produto = produtoRepository.findById(id);
        return produto.orElse(null); // Retorna o produto ou null se não encontrar
    }

    // Método para Excluir [cite: 10]
    public void excluir(Long id) {
        produtoRepository.deleteById(id);
    }
}