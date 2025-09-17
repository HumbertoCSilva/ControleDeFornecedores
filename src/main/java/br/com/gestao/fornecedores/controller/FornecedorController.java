package br.com.gestao.fornecedores.controller;

import br.com.gestao.fornecedores.repository.CategoriaRepository;
import br.com.gestao.fornecedores.repository.FornecedorRepository;
import br.com.gestao.fornecedores.model.Fornecedor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import br.com.gestao.fornecedores.service.FornecedorService; // Importe o service
import br.com.gestao.fornecedores.repository.CategoriaRepository; // Ainda precisamos dele por enquanto

@Controller
@RequestMapping("/fornecedores")
public class FornecedorController {

    @Autowired
    private FornecedorService fornecedorService;

    @Autowired
    private CategoriaRepository categoriaRepository;

    // --- TELA INICIAL: LISTA DE FORNECEDORES ---
    @GetMapping
    public String listarFornecedores(Model model) {
        model.addAttribute("listaFornecedores", fornecedorService.findAll());
        return "fornecedores/index"; // Retorna o arquivo templates/fornecedores/index.html
    }

    // --- FORMULÁRIO DE NOVO FORNECEDOR ---
    @GetMapping("/novo")
    public String novoFornecedorForm(Model model) {
        model.addAttribute("fornecedor", new Fornecedor());
        model.addAttribute("categorias", categoriaRepository.findAll());
        return "fornecedores/form"; // Retorna o arquivo templates/fornecedores/form.html
    }

    // --- SALVAR NOVO OU ATUALIZAR UM FORNECEDOR ---
    @PostMapping("/salvar")
    public String salvarFornecedor(@ModelAttribute Fornecedor fornecedor) {
        fornecedorService.save(fornecedor);
        return "redirect:/fornecedores"; // Redireciona para a lista
    }

    // --- FORMULÁRIO DE EDIÇÃO ---
    @GetMapping("/editar/{id}")
    public String editarFornecedorForm(@PathVariable Long id, Model model) {
        Fornecedor fornecedor = fornecedorService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID de fornecedor inválido:" + id));
        model.addAttribute("fornecedor", fornecedor);
        model.addAttribute("categorias", categoriaRepository.findAll());
        return "fornecedores/form";
    }

    // --- DELETAR FORNECEDOR ---
    @GetMapping("/deletar/{id}")
    public String deletarFornecedor(@PathVariable Long id) {
        fornecedorService.deleteById(id);
        return "redirect:/fornecedores";
    }
}