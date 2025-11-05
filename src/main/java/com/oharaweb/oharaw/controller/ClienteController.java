package com.oharaweb.oharaw.controller;

import com.oharaweb.oharaw.model.Cliente;
import com.oharaweb.oharaw.model.Venda;
import com.oharaweb.oharaw.service.ClienteService;
import com.oharaweb.oharaw.service.VendaService;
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
public class ClienteController {

    @Autowired
    ClienteService clienteService;

    @Autowired
    VendaService vendaService;

    @GetMapping("/cadastroCliente")
    public String cadastro(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "cadastroCliente";
    }

    @PostMapping("/salvar-cliente")
    public String salvarCliente(@ModelAttribute Cliente cliente, Model model) {

        clienteService.criar(cliente);

        return "redirect:/listagemClientes";
    }

    @GetMapping("/listagemClientes")
    public String listaClientes(Model model) {

        model.addAttribute("clientes", clienteService.listarTodos());

        return "listagemClientes";
    }

    @GetMapping("/buscarPorId")
    public String busca(@ModelAttribute Cliente cliente, Model model) {

         cliente = clienteService.getClienteById(cliente.getId());
        
        return "redirect:/cadastroVenda";
    }

    @GetMapping("/excluirCliente")
    public String excluirCliente(Model model, @RequestParam String codigo) {

        Integer idCliente = Integer.parseInt(codigo);
        vendaService.excluirTudoVenda(idCliente);
        clienteService.deletarCliente(idCliente);

        return "redirect:/listagemClientes";
    }

    @GetMapping("/atualizarCliente")
    public String atualizar(Model model, @RequestParam String codigo) {

        Integer idCliente = Integer.parseInt(codigo);
        Cliente encontrado = clienteService.getClienteById(idCliente);
        model.addAttribute("clienteA", encontrado);
        return "atualizarCliente";
    }

    @PostMapping("/atualizar-cliente")
    public String atualizarFilme(@ModelAttribute("cliente") Cliente cliente) {

        clienteService.atualizarCliente(cliente.getId(), cliente);

        return "redirect:/listagemClientes";

    }

    @GetMapping("/informaçoes")
    public String detalhesCliente(Model model, @RequestParam String codigo) {

        Integer idCliente = Integer.parseInt(codigo);

        Cliente encontrado = clienteService.getClienteById(idCliente);

        List<Venda> vendasEncontradas = new ArrayList<>();
        vendasEncontradas = vendaService.listar(idCliente);

        model.addAttribute("cliente", encontrado);
        model.addAttribute("vendas", vendasEncontradas);

        return "informaçoes";
    }

    @GetMapping("/cadastroVenda")
    public String cadastroVenda(Model model) {
        model.addAttribute("venda", new Venda());
        return "cadastroVenda";
    }

    @PostMapping("/salvar-venda")
    public String salvarVenda(@ModelAttribute Cliente cliente, @ModelAttribute Venda venda, Model model) {
       
        venda.setCliente(cliente);

        vendaService.criar(venda);

        return "redirect:/listagemVendas";
        
    }

    @GetMapping("/excluir-venda")
    public String apagarVenda(Model model, @RequestParam String codigo) {

        Integer id = Integer.parseInt(codigo);

        vendaService.deletarVenda(id);

        return "redirect:/listagemClientes";
    }

    @GetMapping("/listagemVendas")
    public String listaVendas(Model model) {

        model.addAttribute("vendas", vendaService.listarTodos());

        return "listagemVendas";
    }
}
