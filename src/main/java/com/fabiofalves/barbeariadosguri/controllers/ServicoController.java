package com.fabiofalves.barbeariadosguri.controllers;

import com.fabiofalves.barbeariadosguri.model.Servico;
import com.fabiofalves.barbeariadosguri.service.ServicoService;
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
@RequestMapping("/servicos")
public class ServicoController {

    private final ServicoService servicoService;

    public ServicoController(ServicoService servicoService) {
        this.servicoService = servicoService;
    }

    @GetMapping("/{id}")
    public Servico buscarServicoPorId(@PathVariable Long id){
        return servicoService.buscarServicoPorId(id);
    }

    @GetMapping("/todos")
    public List<Servico> listarTodosServicos(){
        return servicoService.listarTodosServicos();
    }

    @PostMapping("/salvar")
    public void salvarServico(@RequestBody Servico servico){
        servicoService.salvarServico(servico);
    }

    @PutMapping("/atualizar/{id}")
    public void atualizarServico(@PathVariable Long id, @RequestBody Servico request){
        servicoService.atualizarServico(id, request);
    }

    @DeleteMapping("/deletar/{id}")
    public void deletarServico(@PathVariable Long id){
        servicoService.deletarServico(id);
    }
}
