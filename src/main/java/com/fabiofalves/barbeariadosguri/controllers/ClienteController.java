package com.fabiofalves.barbeariadosguri.controllers;

import com.fabiofalves.barbeariadosguri.model.Cliente;
import com.fabiofalves.barbeariadosguri.service.ClienteService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping(value = "/cadastrar")
    public void cadastrarCliente(@RequestBody Cliente request){
        clienteService.cadastrarCliente(request);
    }

    @GetMapping(value = "/{id}")
    public Cliente obterClientePorId(@PathVariable Long id){
        return clienteService.obterClientePorId(id);
    }

    @GetMapping (value = "/todos")
    public List<Cliente> obterTodosClientes(){
        return clienteService.obterTodosClientes();
    }

    @PutMapping(value = "/atualizar/{id}")
    public void atualizarCliente(@PathVariable Long id, @RequestBody Cliente request){
        clienteService.atualizarCliente(id, request);
    }

    @DeleteMapping(value = "/deletar/{id}")
    public void deletarCliente(@PathVariable Long id){
        clienteService.deletarCliente(id);
    }
}
