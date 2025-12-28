package com.sofka.backend.customer.infrastructure.persistence.mapper;

import com.sofka.backend.customer.domain.model.Cliente;
import com.sofka.backend.customer.infrastructure.persistence.entity.ClienteEntity;
import com.sofka.backend.customer.infrastructure.persistence.entity.PersonaEntity;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public Cliente toDomain(ClienteEntity entity) {
        if (entity == null) {
            return null;
        }

        Cliente cliente = new Cliente();

        cliente.setId(entity.getClienteId());
        cliente.setContrasena(entity.getContrasena());
        cliente.setEstado(entity.getEstado());

        if (entity.getPersonaEntity() != null) {
            PersonaEntity persona = entity.getPersonaEntity();
            cliente.setNombre(persona.getNombre());
            cliente.setGenero(persona.getGenero());
            cliente.setEdad(persona.getEdad());
            cliente.setIdentificacion(persona.getIdentificacion());
            cliente.setDireccion(persona.getDireccion());
            cliente.setTelefono(persona.getTelefono());
        }

        return cliente;
    }

    public ClienteEntity toEntity(Cliente cliente) {
        if (cliente == null) {
            return null;
        }

        ClienteEntity entity = new ClienteEntity();

        entity.setClienteId(cliente.getId());
        entity.setContrasena(cliente.getContrasena());
        entity.setEstado(cliente.getEstado());

        PersonaEntity persona = new PersonaEntity();
        persona.setNombre(cliente.getNombre());
        persona.setGenero(cliente.getGenero());
        persona.setEdad(cliente.getEdad());
        persona.setIdentificacion(cliente.getIdentificacion());
        persona.setDireccion(cliente.getDireccion());
        persona.setTelefono(cliente.getTelefono());

        entity.setPersonaEntity(persona);

        return entity;
    }


}
