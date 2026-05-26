package com.fabiofalves.barbeariadosguri.service;

import com.fabiofalves.barbeariadosguri.model.Servico;
import com.fabiofalves.barbeariadosguri.repository.ServicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicoService {

    private final ServicoRepository servicoRepository;

    public ServicoService(ServicoRepository servicoRepository) {
        this.servicoRepository = servicoRepository;
    }

    public Servico buscarServicoPorId(Long id){
        try{
            return servicoRepository.findById(id).orElse(null);
        }
        catch (Exception e){
            throw new RuntimeException("Erro ao buscar serviço por ID: " + e.getMessage());
        }
        finally {
            System.out.println("Busca de serviço por ID finalizada.");
        }
    }

    public List<Servico> listarTodosServicos(){
        try{
            return servicoRepository.findAll();
        }
        catch (Exception e){
            throw new RuntimeException("Erro ao listar todos os serviços: " + e.getMessage());
        }
        finally {
            System.out.println("Listagem de todos os serviços finalizada.");
        }
    }

    public Servico salvarServico(Servico servico){
        try{
            return servicoRepository.save(servico);
        }
        catch (Exception e){
            throw new RuntimeException("Erro ao salvar serviço: " + e.getMessage());
        }
        finally {
            System.out.println("Salvamento de serviço finalizado.");
        }
    }

    public void atualizarServico (Long id, Servico request){
        try{
            Servico servicoExistente = servicoRepository.findById(id).orElseThrow(() -> new RuntimeException("Serviço não encontrado com ID: " + id));
            servicoExistente.setNomeServico(request.getNomeServico());
            servicoExistente.setPreco(request.getPreco());
            servicoExistente.setDuracao(request.getDuracao());
            servicoRepository.save(servicoExistente);
        }
        catch (Exception e){
            throw new RuntimeException("Erro ao atualizar serviço: " + e.getMessage());
        }
        finally {
            System.out.println("Atualização de serviço finalizada.");
        }
    }

    public void deletarServico(Long id){
        try{
            if (!servicoRepository.existsById(id)) {
                throw new RuntimeException("Serviço não encontrado com ID: " + id);
            }
            servicoRepository.deleteById(id);
        }
        catch (Exception e){
            throw new RuntimeException("Erro ao deletar serviço: " + e.getMessage());
        }
        finally {
            System.out.println("Deleção de serviço finalizada.");
        }
    }
}
