package com.fabiofalves.barbeariadosguri.controllers;

import com.fabiofalves.barbeariadosguri.model.Profissional;
import com.fabiofalves.barbeariadosguri.service.ProfissionalService;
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
@RequestMapping("/profissionais")
public class ProfissionalController {

    private final ProfissionalService profissionalService;

    public ProfissionalController(ProfissionalService profissionalService) {
        this.profissionalService = profissionalService;
    }

    @GetMapping(value = "{id}")
    public Profissional obterProfissionalPorId(@PathVariable Long id){
        return profissionalService.buscarProfissionalPorId(id);
    }

    @GetMapping(value = "/todos")
    public List<Profissional> obterTodosProfissionais(){
        return profissionalService.buscarTodosProfissionais();
    }

    @PostMapping(value = "/cadastrar")
    public void cadastrarProfissional(@RequestBody Profissional request) {
        profissionalService.cadastrarProfissional(request);
    }

    @PutMapping(value = "/atualizar/{id}")
    public void atualizarProfissional(@PathVariable Long id, @RequestBody Profissional request) {
        profissionalService.atualizarProfissional(id, request);
    }

    @DeleteMapping(value = "/deletar/{id}")
    public void deletarProfissional(@PathVariable Long id) {
        profissionalService.deletarProfissional(id);
    }
}
