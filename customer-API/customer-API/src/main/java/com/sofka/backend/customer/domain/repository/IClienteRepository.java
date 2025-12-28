package com.sofka.backend.customer.domain.repository;

import com.sofka.backend.customer.domain.model.Cliente;

import java.util.List;
import java.util.Optional;

public interface IClienteRepository {

    Cliente save(Cliente cliente);

    Optional<Cliente> findById(Long id);

    Optional<Cliente> findByIdentificacion(String identificacion);

    void deleteById(Long id);


}
