package com.fabiofalves.barbeariadosguri.controllers;

import com.fabiofalves.barbeariadosguri.model.Agendamento;
import com.fabiofalves.barbeariadosguri.service.AgendamentoService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/agendamento")
public class AgendamentoController {

    private final AgendamentoService agendamentoService;

    public AgendamentoController(AgendamentoService agendamentoService) {
        this.agendamentoService = agendamentoService;
    }

    @PostMapping("/agendar/{profissionalId}/{clienteId}/{servicoId}/{dataHora}")
    public void agendar(@PathVariable Long profissionalId, @PathVariable Long clienteId, @PathVariable Long servicoId, @PathVariable String dataHora){
        agendamentoService.agendar(profissionalId, clienteId, servicoId, dataHora);
    }

    @GetMapping("/{id}")
    public Agendamento obterAgendamentoPorId(@PathVariable Long id){
        return agendamentoService.obterAgendamentoPorId(id);
    }

    @PutMapping("/cancelar/{id}")
    public void cancelarAgendamento(@PathVariable Long id) {
        agendamentoService.cancelarAgendamento(id);
    }

    @PutMapping("/concluir/{id}")
    public void concluirAgendamento(@PathVariable Long id) {
        agendamentoService.concluirAgendamento(id);
    }

    @PutMapping("/reagendar/{id}/{novaDataHora}")
    public void reagendarAgendamento(@PathVariable Long id, @PathVariable String novaDataHora) {
        agendamentoService.reagendarAgendamento(id, novaDataHora);
    }

    @DeleteMapping("/{id}")
    public void excluirAgendamento(@PathVariable Long id) {
        agendamentoService.excluirAgendamento(id);
    }

    @GetMapping("/todos")
    public List<Agendamento> obterTodosAgendamentos() {
        return agendamentoService.obterTodosAgendamentos();
    }
}
