package com.jrperin.vendas_online.mvc.controller;

import com.jrperin.vendas_online.mvc.model.dto.Cliente;
import com.jrperin.vendas_online.mvc.model.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/v1/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping({"/", ""})
    public List<Cliente> findAllClientes(@RequestParam(required=false) String nome) {
        if (nome != null && !nome.isEmpty()) {
            return this.clienteService.findByNome(nome);
        }
        return this.clienteService.findAll();
    }

    @GetMapping("/{id}")
    public Cliente findById(@PathVariable Integer id) {
        return this.clienteService.findById(id);
    }

    @PostMapping
    public Cliente save(@RequestBody Cliente cliente) {

        try {
            return this.clienteService.save(cliente);
        } catch ( RuntimeException e) {
            // Handle the exception, e.g., log it or return a specific error response
            System.err.println("Error saving cliente: " + e.getMessage());
            return new Cliente(null, null, "Email already exists: " + cliente.getEmail(), null);
        }

    }

    @PutMapping("/{clienteId}")
    public Cliente update(@RequestBody Cliente cliente, @PathVariable Integer clienteId) {

        if (cliente.getId() != null) {
            if (!Objects.equals(cliente.getId(), clienteId)) {;
                throw new IllegalArgumentException("ID in path and body do not match");
            }
        } else {
            cliente.setId(clienteId);
        }
        try {
            return this.clienteService.update(cliente);
        } catch ( RuntimeException e) {
            // Handle the exception, e.g., log it or return a specific error response
            System.err.println("Error updating cliente: " + e.getMessage());
            return new Cliente(null, null, e.getMessage(), null);
        }
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Integer id) {
        return this.clienteService.deleteById(id);
    }

    @GetMapping("/count")
    public Integer count() {
        return this.clienteService.count();
    }

}
