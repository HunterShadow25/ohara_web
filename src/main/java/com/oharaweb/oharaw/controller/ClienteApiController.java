
package com.oharaweb.oharaw.controller;

import com.oharaweb.oharaw.model.Cliente;

import com.oharaweb.oharaw.service.ClienteService;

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
@RequestMapping("/cliente")
public class ClienteApiController {
    
     @Autowired
    ClienteService clienteService;
    
    @GetMapping("/listar")
    public ResponseEntity<List> listar() {
        List<Cliente> listaClientes = clienteService.listarTodos();

        return new ResponseEntity<>(listaClientes, HttpStatus.OK);
    }

    @GetMapping("/pesquisar/{id}")

    public ResponseEntity<Cliente> getClienteById(@PathVariable Integer id) {

        Cliente cliente = clienteService.getClienteById(id);

        return new ResponseEntity<>(cliente, HttpStatus.OK);
    }
    @GetMapping("/pesquisa/{nome}")

    public ResponseEntity<Cliente> getClienteByNome(@PathVariable String nome) {

        Cliente cliente = clienteService.getClienteByNome(nome);

        return new ResponseEntity<>(cliente, HttpStatus.OK);
    }

    @PostMapping("/adicionar")
    public ResponseEntity<Cliente> addCliente(@RequestBody Cliente cliente) {
        var novocliente = clienteService.criar(cliente);
        return new ResponseEntity<>(novocliente, HttpStatus.CREATED);
    }

    @PutMapping("/atualizar/{id}")

    public ResponseEntity<Cliente> atualizarCliente(@PathVariable Integer id, @RequestBody Cliente cliente) {

        var clienteAtualizado = clienteService.atualizarCliente(id, cliente);
        return new ResponseEntity<>(clienteAtualizado, HttpStatus.OK);
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity deletarCliente(@PathVariable Integer id) {

        clienteService.deletarCliente(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}

