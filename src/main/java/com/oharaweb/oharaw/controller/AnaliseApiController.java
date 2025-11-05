
package com.oharaweb.oharaw.controller;

import com.oharaweb.oharaw.model.Analise;
import com.oharaweb.oharaw.service.AnaliseService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/analise")
public class AnaliseApiController {
    
    
    @Autowired
    AnaliseService AnaliseService;
    
     @PostMapping("/adicionar")
    public ResponseEntity<Analise> addAnalise(@RequestBody Analise ana) {
        var novaAnalise = AnaliseService.criar(ana);
        return new ResponseEntity<>(novaAnalise, HttpStatus.CREATED);
    }
    
    @GetMapping("/pesquisar/{idLivro}")

    public ResponseEntity<List> listarAnalises(@PathVariable Integer idLivro) {

       List<Analise> lista =AnaliseService.listar(idLivro);

        return new ResponseEntity<>(lista, HttpStatus.OK);
    }
    @DeleteMapping("/deletar/{id}")
    public ResponseEntity deletarAnalise(@PathVariable Integer id) {

        AnaliseService.deletarAnalise(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    
    
}
