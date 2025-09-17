package br.com.gestao.fornecedores.controller;

import br.com.gestao.fornecedores.model.Categoria;
import br.com.gestao.fornecedores.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public String listarCategorias(Model model) {
        model.addAttribute("listaCategorias", categoriaService.findAll());
        return "categorias/index";
    }

    @GetMapping("/novo")
    public String novaCategoriaForm(Model model) {
        model.addAttribute("categoria", new Categoria());
        return "categorias/form";
    }

    @PostMapping("/salvar")
    public String salvarCategoria(@ModelAttribute Categoria categoria) {
        System.out.println(">>> Categoria recebida do formulário: NOME = " + categoria.getNome() + ", DESCRICAO = " + categoria.getDescricao());

        categoriaService.save(categoria);
        return "redirect:/categorias";
    }

    @GetMapping("/editar/{id}")
    public String editarCategoriaForm(@PathVariable Long id, Model model) {
        Categoria categoria = categoriaService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID de categoria inválido: " + id));
        model.addAttribute("categoria", categoria);
        return "categorias/form";
    }

    @GetMapping("/deletar/{id}")
    public String deletarCategoria(@PathVariable Long id) {
        categoriaService.deleteById(id);
        return "redirect:/categorias";
    }
}