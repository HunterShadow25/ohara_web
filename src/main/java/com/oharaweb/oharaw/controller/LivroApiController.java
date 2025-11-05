
package com.oharaweb.oharaw.controller;

import com.oharaweb.oharaw.model.Livro;
import com.oharaweb.oharaw.service.LivroService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;




@RestController
@RequestMapping("/livro")
public class LivroApiController {
    
    @Autowired
    LivroService livroService;
    
    @GetMapping("/listar")
    public ResponseEntity<List> listar() {
        List<Livro> listaLivros = livroService.listarTodos();

        return new ResponseEntity<>(listaLivros, HttpStatus.OK);
    }

    @GetMapping("/pesquisar/{id}")

    public ResponseEntity<Livro> getLivroById(@PathVariable Integer id) {

        Livro livro = livroService.getLivroById(id);

        return new ResponseEntity<>(livro, HttpStatus.OK);
    }

    @PostMapping("/adicionar")
    public ResponseEntity<Livro> addLivro(@RequestBody Livro livro) {
        var novolivro = livroService.criar(livro);
        return new ResponseEntity<>(novolivro, HttpStatus.CREATED);
    }

    @PutMapping("/atualizar/{id}")

    public ResponseEntity<Livro> atualizarLivro(@PathVariable Integer id, @RequestBody Livro livro) {

        var livroAtualizado = livroService.atualizarLivro(id, livro);
        return new ResponseEntity<>(livroAtualizado, HttpStatus.OK);
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity deletarLivro(@PathVariable Integer id) {

        livroService.deletarLivro(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
