/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.oharaweb.oharaw.controller;


import com.oharaweb.oharaw.model.Venda;
import com.oharaweb.oharaw.service.VendaService;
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
@RequestMapping("/venda")
public class VendaApiController {
    
     @Autowired
    VendaService vendaService;
    
     @PostMapping("/adicionar")
    public ResponseEntity<Venda> addVenda(@RequestBody Venda venda) {
        var novaVenda = vendaService.criar(venda);
        return new ResponseEntity<>(novaVenda, HttpStatus.CREATED);
    }
    
    @GetMapping("/pesquisar/{idCliente}")
    public ResponseEntity<List> listarVendas(@PathVariable Integer idCliente) {

       List<Venda> lista =vendaService.listar(idCliente);

        return new ResponseEntity<>(lista, HttpStatus.OK);
    }
    
     @GetMapping("/listar")
    public ResponseEntity<List> listarTodas() {
        List<Venda> listaVendas = vendaService.listarTodos();

        return new ResponseEntity<>(listaVendas, HttpStatus.OK);
    }
    
    @DeleteMapping("/deletar/{id}")
    public ResponseEntity deletarVenda(@PathVariable Integer id) {

        vendaService.deletarVenda(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    
    
}

