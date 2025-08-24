package com.jrperin.vendas_online.mvc.model.repository;

import com.jrperin.vendas_online.mvc.model.dto.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
    List<Cliente> findByNomeContainingIgnoreCase(String nome);

    Cliente findByEmail(String email);
}
