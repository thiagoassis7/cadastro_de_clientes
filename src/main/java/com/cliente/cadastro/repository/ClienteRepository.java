package com.cliente.cadastro.repository;

import com.cliente.cadastro.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

        Optional<Cliente> findBycpf(String cpf);
        boolean existsBycpf(String cpf);
        void deleteByCpf(String cpf);
}
