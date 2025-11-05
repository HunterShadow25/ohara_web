
package com.oharaweb.oharaw.service;

import com.oharaweb.oharaw.model.Cliente;
import com.oharaweb.oharaw.repository.ClienteRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {
    
    @Autowired
    ClienteRepository clienteRepository;
    
    
     public Cliente criar(Cliente cliente) {

        cliente.setId(null);
        clienteRepository.save(cliente);
        return cliente;

    }

    public List<Cliente> listarTodos() {

        return clienteRepository.findAll();

    }
    public Cliente getClienteByNome(String nome) {

       return clienteRepository.findByNome(nome);

    }

    public Cliente getClienteById(Integer id) {

        return clienteRepository.findById(id).orElseThrow();

    }

    public void deletarCliente(Integer id) {

        Cliente cliente = getClienteById(id);

        clienteRepository.deleteById(cliente.getId());

    }

    public Cliente atualizarCliente(Integer id, Cliente clienteRequest) {

        Cliente cliente = getClienteById(id);

        cliente.setNome(clienteRequest.getNome());

        cliente.setEmail(clienteRequest.getEmail());
        
        cliente.setTelefone(clienteRequest.getTelefone());
        
        cliente.setCpf(clienteRequest.getCpf());

        clienteRepository.save(cliente);

        return cliente;

    }
    
    
    
    
    
    
    
    
    
}
