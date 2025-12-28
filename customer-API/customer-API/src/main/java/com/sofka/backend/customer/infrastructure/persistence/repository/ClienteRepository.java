package com.sofka.backend.customer.infrastructure.persistence.repository;

import com.sofka.backend.customer.domain.model.Cliente;
import com.sofka.backend.customer.domain.repository.IClienteRepository;
import com.sofka.backend.customer.infrastructure.persistence.entity.ClienteEntity;
import com.sofka.backend.customer.infrastructure.persistence.entity.PersonaEntity;
import com.sofka.backend.customer.infrastructure.persistence.mapper.ClienteMapper;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class ClienteRepository implements IClienteRepository {


    @Autowired
    private ClienteJpaRepository clienteJpaRepository;

    @Autowired
    private ClienteMapper clienteMapper;

    @Override
    @Transactional()
    public Cliente save(Cliente cliente) {
        ClienteEntity row;

        if (cliente.getId() != null) {
            row = clienteJpaRepository.findById(cliente.getId())
                    .orElseThrow(() ->
                            new RuntimeException("Cliente no encontrado"));

            row.setContrasena(cliente.getContrasena());

            PersonaEntity persona = row.getPersonaEntity();
            persona.setNombre(cliente.getNombre());
            persona.setGenero(cliente.getGenero());
            persona.setEdad(cliente.getEdad());
            persona.setIdentificacion(cliente.getIdentificacion());
            persona.setDireccion(cliente.getDireccion());
            persona.setTelefono(cliente.getTelefono());

        } else {
            row = clienteMapper.toEntity(cliente);
        }

        row = clienteJpaRepository.save(row);
        return clienteMapper.toDomain(row);
    }

    @Override
    public Optional<Cliente> findById(Long id) {
        Optional<ClienteEntity> clienteEntityOptional = clienteJpaRepository.findById(id);
        return clienteEntityOptional.map(clienteEntity -> clienteMapper.toDomain(clienteEntity));
    }

    @Override
    public Optional<Cliente> findByIdentificacion(String identificacion) {
        Optional<ClienteEntity> clienteEntityOptional = clienteJpaRepository.findByPersonaEntityIdentificacion(identificacion);
        return clienteEntityOptional.map(clienteEntity -> clienteMapper.toDomain(clienteEntity));
    }

    @Override
    public void deleteById(Long id) {
        clienteJpaRepository.deleteById(id);

    }
}
