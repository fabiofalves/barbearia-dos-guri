package com.fabiofalves.barbeariadosguri.service;

import com.fabiofalves.barbeariadosguri.model.Agendamento;
import com.fabiofalves.barbeariadosguri.model.AgendamentoServico;
import com.fabiofalves.barbeariadosguri.model.enums.Status;
import com.fabiofalves.barbeariadosguri.repository.AgendamentoRepository;
import com.fabiofalves.barbeariadosguri.repository.AgendamentoServicoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;
    private final ClienteService clienteService;
    private final ServicoService servicoService;
    private final ProfissionalService profissionalService;
    private final AgendamentoServicoRepository agendamentoServicoRepository;

    public AgendamentoService(ProfissionalService profissionalService, AgendamentoRepository agendamentoRepository, ClienteService clienteService, ServicoService servicoService, AgendamentoServicoRepository agendamentoServicoRepository) {
        this.agendamentoRepository = agendamentoRepository;
        this.clienteService = clienteService;
        this.servicoService = servicoService;
        this.profissionalService = profissionalService;
        this.agendamentoServicoRepository = agendamentoServicoRepository;
    }

    @Transactional
    public void agendar (Long profissionalId, Long clienteId, Long servicoId, String dataHora){
       try{
           if(temErroNaData(dataHora)){
               throw new IllegalArgumentException("Data e hora inválidas.");
           }
           Agendamento agendamento = criarAgendamento(profissionalId, clienteId, servicoId, dataHora);
           agendamentoRepository.save(agendamento);
           salvarAgendamentoServico(agendamento, servicoId);
       }catch (Exception e){
           System.out.println("Erro ao criar agendamento: " + e.getMessage());
       }
       finally {
           System.out.println("Operação de criação de agendamento finalizada.");
       }

    }

    public Agendamento obterAgendamentoPorId(Long id){
        try{
            return agendamentoRepository.findById(id).orElse(null);
        }
        catch (Exception e){
            System.out.println("Erro ao obter agendamento: " + e.getMessage());
            return null;
        }
        finally {
            System.out.println("Operação de obtenção de agendamento finalizada.");
        }
    }

    public void cancelarAgendamento(Long id){
        try{
            Agendamento agendamento = agendamentoRepository.findById(id).orElse(null);
            if(agendamento != null){
                agendamento.setStatus(Status.CANCELADO);
                agendamentoRepository.save(agendamento);
                System.out.println("Agendamento cancelado com sucesso: " + id);
            } else {
                System.out.println("Agendamento não encontrado: " + id);
            }
        }
        catch (Exception e){
            System.out.println("Erro ao cancelar agendamento: " + e.getMessage());
        }
        finally {
            System.out.println("Operação de cancelamento de agendamento finalizada.");
        }
    }

    public void concluirAgendamento(Long id){
        try{
            Agendamento agendamento = agendamentoRepository.findById(id).orElse(null);
            if(agendamento != null){
                agendamento.setStatus(Status.CONCLUIDO);
                agendamentoRepository.save(agendamento);
                System.out.println("Agendamento concluído com sucesso: " + id);
            } else {
                System.out.println("Agendamento não encontrado: " + id);
            }
        }
        catch (Exception e){
            System.out.println("Erro ao concluir agendamento: " + e.getMessage());
        }
        finally {
            System.out.println("Operação de conclusão de agendamento finalizada.");
        }
    }

    public void reagendarAgendamento(Long id, String novaDataHora){
        try{
            if(temErroNaData(novaDataHora)){
                throw new IllegalArgumentException("Data e hora inválidas.");
            }
            Agendamento agendamento = agendamentoRepository.findById(id).orElse(null);
            if(agendamento != null){
                agendamento.setDataHoraAgendamento(LocalDateTime.parse(novaDataHora));
                agendamentoRepository.save(agendamento);
                System.out.println("Agendamento reagendado com sucesso: " + id);
            } else {
                System.out.println("Agendamento não encontrado: " + id);
            }
        }
        catch (Exception e){
            System.out.println("Erro ao reagendar agendamento: " + e.getMessage());
        }
        finally {
            System.out.println("Operação de reagendamento de agendamento finalizada.");
        }
    }

    public void deletarAgendamento(Long id){
        try{
            if(agendamentoRepository.existsById(id)){
                agendamentoRepository.deleteById(id);
                System.out.println("Agendamento excluído com sucesso: " + id);
            } else {
                System.out.println("Agendamento não encontrado para exclusão: " + id);
            }
        }
        catch (Exception e){
            System.out.println("Erro ao excluir agendamento: " + e.getMessage());
        }
        finally {
            System.out.println("Operação de exclusão de agendamento finalizada.");
        }
    }

    public List<Agendamento> obterTodosAgendamentos(){
        try{
            return agendamentoRepository.findAll();
        }
        catch (Exception e){
            System.out.println("Erro ao obter agendamentos: " + e.getMessage());
            return null;
        }
        finally {
            System.out.println("Operação de obtenção de agendamentos finalizada.");
        }
    }

    public Agendamento criarAgendamento (Long profissionalId, Long clienteId, Long servicoId, String dataHora){
        Agendamento agendamento = new Agendamento();

        agendamento.setProfissional(profissionalService.buscarProfissionalPorId(profissionalId));
        agendamento.setCliente(clienteService.obterClientePorId(clienteId));
        agendamento.setDataHoraAgendamento(LocalDateTime.parse(dataHora));
        agendamento.setRegistroDataHora(LocalDateTime.now());
        agendamento.setStatus(Status.AGENDADO);

        return agendamento;
    }

    public void salvarAgendamentoServico (Agendamento agendamento, Long servicoId){
        AgendamentoServico agendamentoServico = new AgendamentoServico();
        agendamentoServico.setAgendamento(agendamento);
        agendamentoServico.setServico(servicoService.buscarServicoPorId(servicoId));
        agendamentoServico.setPrecoTotal(servicoService.buscarServicoPorId(servicoId).getPreco());
        agendamentoServico.setDuracaoTotal(servicoService.buscarServicoPorId(servicoId).getDuracao());

        agendamentoServicoRepository.save(agendamentoServico);
    }

    public boolean temErroNaData(String dataHora){

        //Se a data e hora estiverem nulas ou vazias, retorna verdadeiro
        if(dataHora == null || dataHora.isEmpty()){
            return true;
        }
        //se a data do agendamento for menor que a data atual, retorna verdadeiro
        LocalDateTime dataHoraAgendamento = LocalDateTime.parse(dataHora);
        if(dataHoraAgendamento.isBefore(LocalDateTime.now())) {
            return true;
        }

        return false;
    }

}
