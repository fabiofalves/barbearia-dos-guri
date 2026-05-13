package com.fabiofalves.barbeariadosguri.controllers;

import com.fabiofalves.barbeariadosguri.model.Cliente;
import com.fabiofalves.barbeariadosguri.service.ClienteService;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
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
    @ResponseStatus(value = HttpStatus.CREATED)
    public void cadastrarCliente(@RequestBody Cliente request){
        clienteService.cadastrarCliente(request);
    }

    @GetMapping(value = "/{id}")
    public Cliente obterClientePorId(@PathVariable Long id){
        return clienteService.obterClientePorId(id);
    }

    @GetMapping
    public List<Cliente> obterTodosClientes(){
        return clienteService.obterTodosClientes();
    }
}
