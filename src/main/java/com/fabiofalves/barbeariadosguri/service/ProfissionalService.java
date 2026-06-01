package com.fabiofalves.barbeariadosguri.service;

import com.fabiofalves.barbeariadosguri.model.Profissional;
import com.fabiofalves.barbeariadosguri.repository.ProfissionalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfissionalService {

    private final ProfissionalRepository profissionalRepository;

    public ProfissionalService(ProfissionalRepository profissionalRepository) {
        this.profissionalRepository = profissionalRepository;
    }

    public Profissional buscarProfissionalPorId(Long id){
        try{
            return profissionalRepository.findById(id).orElse(null);
        } catch (Exception e) {
            System.out.println("Erro ao buscar profissional: " + e.getMessage());
            return null;
        } finally {
            System.out.println("Operação de busca de profissional finalizada.");
        }
    }

    public List<Profissional> buscarTodosProfissionais(){
        try{
            return profissionalRepository.findAll();
        } catch (Exception e) {
            System.out.println("Erro ao buscar profissionais: " + e.getMessage());
            return null;
        } finally {
            System.out.println("Operação de busca de profissionais finalizada.");
        }
    }

    public void cadastrarProfissional(Profissional request){
        try{
            profissionalRepository.save(request);
            System.out.println("Profissional criado com sucesso: " + request.getNome());
        } catch (Exception e) {
            System.out.println("Erro ao criar profissional: " + e.getMessage());
        } finally {
            System.out.println("Operação de criação de profissional finalizada.");
        }
    }

    public void atualizarProfissional(Long id, Profissional request){
        try{
            Profissional profissionalExistente = profissionalRepository.findById(id).orElse(null);
            if (profissionalExistente != null) {
                profissionalExistente.setNome(request.getNome());
                profissionalExistente.setEmail(request.getEmail());
                profissionalExistente.setTelefone(request.getTelefone());
                profissionalExistente.setEspecialidade(request.getEspecialidade());
                profissionalRepository.save(profissionalExistente);
                System.out.println("Profissional atualizado com sucesso: " + request.getNome());
            } else {
                System.out.println("Profissional não encontrado para atualização: ID " + id);
            }
        } catch (Exception e) {
            System.out.println("Erro ao atualizar profissional: " + e.getMessage());
        } finally {
            System.out.println("Operação de atualização de profissional finalizada.");
        }
    }

    public void deletarProfissional(Long id) {
        try{
            if (profissionalRepository.existsById(id)) {
                profissionalRepository.deleteById(id);
                System.out.println("Profissional deletado com sucesso: ID " + id);
            } else {
                System.out.println("Profissional não encontrado para deleção: ID " + id);
            }
        } catch (Exception e) {
            System.out.println("Erro ao deletar profissional: " + e.getMessage());
        } finally {
            System.out.println("Operação de deleção de profissional finalizada.");
        }
    }
}
