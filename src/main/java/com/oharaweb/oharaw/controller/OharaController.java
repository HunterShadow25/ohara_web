/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.oharaweb.oharaw.controller;

import com.oharaweb.oharaw.model.Analise;
import com.oharaweb.oharaw.model.Livro;
import com.oharaweb.oharaw.service.AnaliseService;
import com.oharaweb.oharaw.service.LivroService;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class OharaController {

    @Autowired
    LivroService livroService;

    @Autowired
    AnaliseService analiseService;
    
    
    
    @GetMapping("/")

    public String inicio() {
        return "inicio";
    }

    @GetMapping("/cadastroLivro")
    public String cadastro(Model model) {
        model.addAttribute("livro", new Livro());
        return "cadastroLivro";
    }

    @PostMapping("/salvar-livro")
    public String salvarLivro(@ModelAttribute Livro livro, Model model) {

        livroService.criar(livro);

        return "redirect:/listagemLivros";
    }

    @GetMapping("/listagemLivros")
    public String listaLivros(Model model) {

        model.addAttribute("livros", livroService.listarTodos());

        return "listagemLivros";
    }

    @GetMapping("/excluir")
    public String excluir(Model model, @RequestParam String codigo) {

        Integer idlivro = Integer.parseInt(codigo);
        analiseService.excluirTudoAnalise(idlivro);
        livroService.deletarLivro(idlivro);

        return "redirect:/listagemLivros";
    }
     @GetMapping("/analise")
    public String detalhes(Model model, @RequestParam String codigo) {

        Integer idLivro = Integer.parseInt(codigo);

        Livro encontrado = livroService.getLivroById(idLivro);

        List<Analise> analiseEncontradas = new ArrayList<>();
        analiseEncontradas = analiseService.listar(idLivro);

        model.addAttribute("livro", encontrado);
        model.addAttribute("analise", new Analise());
        model.addAttribute("analises", analiseEncontradas);
        
        return "analise";
    }
     @PostMapping("/gravar-analise")
    public String salvarAnalise(@ModelAttribute Livro livro, @ModelAttribute Analise analise, Model model) {

        analise.setLivro(livro);

        analiseService.criar(analise);

        return "redirect:/listagemLivros";
    }
      @GetMapping("/excluir-analise")
    public String apagarAnalise(Model model, @RequestParam String codigo) {

        Integer idLivro = Integer.parseInt(codigo);

        analiseService.deletarAnalise(idLivro);

        return "redirect:/listagemLivros";
    }
    @GetMapping("/atualizarLivro")
    public String atualizar(Model model, @RequestParam String codigo) {

        Integer idLivro = Integer.parseInt(codigo);
        Livro encontrado = livroService.getLivroById(idLivro);
        model.addAttribute("livroA", encontrado);
        return "atualizarLivro";
    }

    @PostMapping("/atualizar-livro")
    public String atualizarFilme(@ModelAttribute("filme") Livro livro) {

        livroService.atualizarLivro(livro.getId(), livro);

        return "redirect:/listagemLivros";

    }
}
