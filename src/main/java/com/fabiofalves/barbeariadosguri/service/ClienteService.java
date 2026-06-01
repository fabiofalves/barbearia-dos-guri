package com.fabiofalves.barbeariadosguri.service;

import com.fabiofalves.barbeariadosguri.model.Cliente;
import com.fabiofalves.barbeariadosguri.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService (ClienteRepository clienteRepository){
        this.clienteRepository = clienteRepository;
    }

    public void cadastrarCliente(Cliente request){
        try{
            clienteRepository.save(request);
            System.out.println("Cliente criado com sucesso: " + request.getNome());
        }
        catch (Exception e){
            System.out.println("Erro ao criar cliente: " + e.getMessage());
        }
        finally {
            System.out.println("Operação de criação de cliente finalizada.");
        }
    }

    public Cliente obterClientePorId(Long id){
        try{
            return clienteRepository.findById(id).orElse(null);
        }
        catch (Exception e){
            System.out.println("Erro ao obter cliente: " + e.getMessage());
            return null;
        }
        finally {
            System.out.println("Operação de obtenção de cliente finalizada.");
        }
    }

    public List<Cliente> obterTodosClientes(){
        try{
            return clienteRepository.findAll();
        }
        catch (Exception e){
            System.out.println("Erro ao obter clientes: " + e.getMessage());
            return null;
        }
        finally {
            System.out.println("Operação de obtenção de clientes finalizada.");
        }
    }

    public void atualizarCliente(Long id, Cliente request){
        try{
            Cliente clienteExistente = clienteRepository.findById(id).orElse(null);
            if (clienteExistente != null) {
                clienteExistente.setNome(request.getNome());
                clienteExistente.setEmail(request.getEmail());
                clienteExistente.setTelefone(request.getTelefone());
                clienteRepository.save(clienteExistente);
                System.out.println("Cliente atualizado com sucesso: " + clienteExistente.getNome());
            } else {
                System.out.println("Cliente não encontrado para atualização: ID " + id);
            }
        }
        catch (Exception e){
            System.out.println("Erro ao atualizar cliente: " + e.getMessage());
        }
        finally {
            System.out.println("Operação de atualização de cliente finalizada.");
        }
    }

    public void deletarCliente(Long id){
        try{
            if (clienteRepository.existsById(id)) {
                clienteRepository.deleteById(id);
                System.out.println("Cliente deletado com sucesso: ID " + id);
            } else {
                System.out.println("Cliente não encontrado para deleção: ID " + id);
            }
        }
        catch (Exception e){
            System.out.println("Erro ao deletar cliente: " + e.getMessage());
        }
        finally {
            System.out.println("Operação de deleção de cliente finalizada.");
        }
    }

}
