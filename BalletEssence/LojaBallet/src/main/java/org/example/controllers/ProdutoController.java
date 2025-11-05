package org.example.controllers;

import org.example.models.Endereco;
import org.example.models.Produto;
import org.example.services.CepService;
import org.example.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List; // <-- ADICIONE ESTE IMPORT

@Controller
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @Autowired
    private CepService cepService;

    // --- NOVO MÉTODO PRIVADO ---
    // Este método calcula o valor total (preço * quantidade) de uma lista de produtos
    private double calcularValorTotalProdutos(List<Produto> produtos) {
        if (produtos == null) {
            return 0.0;
        }
        // Usando Java Streams para somar (preco * quantidade) de cada produto
        return produtos.stream()
                .mapToDouble(p -> p.getPreco() * p.getQuantidadeEmEstoque())
                .sum();
    }
    // --- FIM DO NOVO MÉTODO ---


    // 1. Listar (Read) - (MODIFICADO)
    @GetMapping
    public String listarProdutos(Model model) {
        List<Produto> produtos = produtoService.listarTodos(); // <-- MUDANÇA
        double valorTotalProdutos = calcularValorTotalProdutos(produtos); // <-- MUDANÇA

        model.addAttribute("listaProdutos", produtos); // <-- MUDANÇA
        model.addAttribute("valorTotalPedido", valorTotalProdutos); // <-- MUDANÇA (Envia o total s/ frete)

        return "lista-produtos";
    }

    // 2. Mostrar formulário de Cadastro (Create)
    @GetMapping("/novo")
    public String mostrarFormularioNovo(Model model) {
        model.addAttribute("produto", new Produto());
        return "form-produto";
    }

    // 3. Salvar (para Create e Update)
    @PostMapping("/salvar")
    public String salvarProduto(@ModelAttribute("produto") Produto produto) {
        produtoService.salvar(produto);
        return "redirect:/produtos";
    }

    // 4. Mostrar formulário de Edição (Update)
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Produto produto = produtoService.buscarPorId(id);
        model.addAttribute("produto", produto);
        return "form-produto";
    }

    // 5. Excluir (Delete)
    @GetMapping("/excluir/{id}")
    public String excluirProduto(@PathVariable Long id) {
        produtoService.excluir(id);
        return "redirect:/produtos";
    }

    // 6. Simular CEP - (MODIFICADO)
    @PostMapping("/simular-cep")
    public String simularCep(@RequestParam("cep") String cep, Model model) {

        Endereco enderecoEncontrado = null;
        double valorFrete = 0.0;

        try {
            enderecoEncontrado = cepService.buscarEnderecoPorCep(cep);
        } catch (Exception e) {
            System.err.println("Erro ao buscar CEP: " + e.getMessage());
        }

        if (enderecoEncontrado != null && enderecoEncontrado.getUf() != null) {
            switch (enderecoEncontrado.getUf().toUpperCase()) {
                case "SP": valorFrete = 10.50; break;
                case "RJ": case "MG": case "ES": valorFrete = 18.00; break;
                default: valorFrete = 25.00;
            }
        }

        // --- MUDANÇAS AQUI ---
        List<Produto> produtos = produtoService.listarTodos(); // Pega os produtos
        double valorTotalProdutos = calcularValorTotalProdutos(produtos); // Calcula o total deles
        double valorTotalPedido = valorTotalProdutos + valorFrete; // Soma o frete

        model.addAttribute("endereco", enderecoEncontrado);
        model.addAttribute("valorFrete", valorFrete);
        model.addAttribute("listaProdutos", produtos);
        model.addAttribute("valorTotalPedido", valorTotalPedido); // <-- Envia o TOTAL FINAL
        // --- FIM DAS MUDANÇAS ---

        return "lista-produtos";
    }
}