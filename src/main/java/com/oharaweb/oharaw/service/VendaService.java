/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.oharaweb.oharaw.service;

import com.oharaweb.oharaw.model.Venda;
import com.oharaweb.oharaw.repository.VendaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VendaService {

    @Autowired
    VendaRepository vendaRepository;

    public Venda criar(Venda venda) {

        venda.setId(null);
        vendaRepository.save(venda);
        return venda;

    }
    public List<Venda> listarTodos() {

        return vendaRepository.findAll();

    }

    public List<Venda> listar(Integer id) {

        return vendaRepository.findByClienteId(id);

    }

    public Venda getVendaById(Integer id) {

        return vendaRepository.findById(id).orElseThrow();

    }

    public Venda atualizarVenda(Integer id, Venda vendaRequest) {

        Venda venda = getVendaById(id);

        venda.setItem(vendaRequest.getItem());
        venda.setQuantidade(vendaRequest.getQuantidade());
        venda.setPagamento(vendaRequest.getPagamento());
        venda.setTotal(vendaRequest.getTotal());

        vendaRepository.save(venda);

        return venda;

    }

    public void deletarUmaVenda(Integer idVenda) {

        Venda venda = getVendaById(idVenda);

        vendaRepository.deleteById(venda.getId());

    }

    public void excluirTudoVenda(Integer idCliente) {
        for (Venda reg : listar(idCliente)) {
            deletarVenda(reg.getId());
        }

    }

    public void deletarVenda(Integer idVenda) {
        Venda ObjEcontrado = vendaRepository.findById(idVenda).orElseThrow();
        vendaRepository.deleteById(ObjEcontrado.getId());
    }
}


