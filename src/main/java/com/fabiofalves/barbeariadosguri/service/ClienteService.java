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

}
