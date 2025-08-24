package com.jrperin.vendas_online.mvc.model.service;

import com.jrperin.vendas_online.mvc.model.dto.Cliente;
import com.jrperin.vendas_online.mvc.model.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;

    @Autowired
    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    public Cliente findById(Integer id) {
        Optional<Cliente> optionalCliente = clienteRepository.findById(id);
        return optionalCliente.orElse(null);
    }

    public Cliente save(Cliente cliente) {
        // Verifica se já existe um cliente com o mesmo email
        Cliente existenteCliente = clienteRepository.findByEmail(cliente.getEmail());
       if (existenteCliente != null && !existenteCliente.getId().equals(cliente.getId())) {
            throw new RuntimeException("Email already exists: " + cliente.getEmail());
        }
        return clienteRepository.save(cliente);
    }

    public Cliente update(Cliente cliente) {

        // Verifica se existe o cliente com o ID informado para atualizar
        Optional<Cliente> existenteCliente = clienteRepository.findById(cliente.getId());
        if (existenteCliente.isEmpty()) {
            throw new RuntimeException("Cliente not found with ID: " + cliente.getId());
        }

        // Verifica se jã não existe outro cliente com o email informado
        Cliente clienteComMesmoEmail = clienteRepository.findByEmail(cliente.getEmail());
        if (clienteComMesmoEmail != null){
            System.out.println("Econtrado cliente com mesmo email: " + clienteComMesmoEmail);
            if (!clienteComMesmoEmail.getId().equals(cliente.getId()) &&
                    clienteComMesmoEmail.getEmail().equals(cliente.getEmail())) {
                throw new RuntimeException("Email already exists for another user: " + cliente.getEmail());
            }
        } else {
                System.out.println("Não existe conflito de email para o cliente: " + cliente);
        }

        System.out.println("Atualizando cliente: " + cliente);
        return clienteRepository.save(cliente);
    }

    public boolean deleteById(Integer id) {
        try {
            clienteRepository.deleteById(id);
            return true;
        } catch (Exception exception) {
            return false;
        }
    }

    public Integer count() {
        return Math.toIntExact(clienteRepository.count());
    }

    public List<Cliente> findByNome(String nome) {
        return clienteRepository.findByNomeContainingIgnoreCase(nome);
    }
}
