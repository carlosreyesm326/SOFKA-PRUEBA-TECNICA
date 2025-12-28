package com.sofka.backend.customer.application.service;

import ch.qos.logback.core.net.server.Client;
import com.sofka.backend.customer.domain.dto.ClienteResponse;
import com.sofka.backend.customer.domain.dto.MessageData;
import com.sofka.backend.customer.domain.model.Cliente;
import com.sofka.backend.customer.domain.repository.IClienteRepository;
import com.sofka.backend.customer.domain.request.ClienteRequest;
import com.sofka.backend.customer.domain.request.ClienteUpdateRequest;
import com.sofka.backend.customer.domain.service.IClienteService;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.ui.Model;

import java.util.Optional;


@AllArgsConstructor
public class ClienteService implements IClienteService {

    private IClienteRepository clienteRepository;

    private PasswordEncoder passwordEncoder;


    @Override
    public MessageData createCliente(ClienteRequest request) {

        Optional<Cliente> clienteExistente  = clienteRepository.findByIdentificacion(request.getIdentificacion());

        if (clienteExistente.isPresent()){
            return new MessageData(Boolean.FALSE, "Ya existe un cliente registrado con este numero de identificación anterioridad");
        }

        Cliente clienteModel = new Cliente();
        clienteModel.setNombre(request.getNombre());
        clienteModel.setGenero(request.getGenero());
        clienteModel.setEdad(request.getEdad());
        clienteModel.setDireccion(request.getDireccion());
        clienteModel.setTelefono(request.getTelefono());
        clienteModel.setContrasena(passwordEncoder.encode(request.getContrasena()));
        clienteModel.setIdentificacion(request.getIdentificacion());
        clienteModel.setEstado(Boolean.TRUE);

        try{
            Cliente clienteResult = clienteRepository.save(clienteModel);
        }catch (Exception e){
            return new MessageData(Boolean.FALSE, "Ha ocurrido un error al registrar el cliente.");
        }

        return new MessageData(Boolean.TRUE, "Cliente registrado exitosamente");
    }

    @Override
    public MessageData uppdateCliente(ClienteUpdateRequest request) {
        Optional<Cliente> clienteExistente =
                clienteRepository.findByIdentificacion(request.getIdentificacion());

        if (clienteExistente.isEmpty()) {
            return new MessageData(Boolean.FALSE, "No existe un cliente con esta identificación");
        }

        Cliente cliente = clienteExistente.get();

        cliente.setNombre(request.getNombre());
        cliente.setGenero(request.getGenero());
        cliente.setEdad(request.getEdad());
        cliente.setDireccion(request.getDireccion());
        cliente.setTelefono(request.getTelefono());

        if (request.getContrasena() != null && !request.getContrasena().isEmpty()) {
            cliente.setContrasena(passwordEncoder.encode(request.getContrasena()));
        }

        try {
            clienteRepository.save(cliente);
        } catch (Exception e) {
            return new MessageData(Boolean.FALSE, "Ha ocurrido un error al actualizar el cliente.");
        }

        return new MessageData(Boolean.TRUE, "Cliente actualizado exitosamente");
    }

    @Override
    public ClienteResponse findById(long id) {

        Optional<Cliente> clienteOpt = clienteRepository.findById(id);

        if (clienteOpt.isEmpty()) {
            return null;
        }

        Cliente cliente = clienteOpt.get();

        ClienteResponse dto = new ClienteResponse();
        dto.setId(cliente.getId());
        dto.setEstado(cliente.getEstado());
        dto.setNombre(cliente.getNombre());
        dto.setGenero(cliente.getGenero());
        dto.setEdad(cliente.getEdad());
        dto.setIdentificacion(cliente.getIdentificacion());
        dto.setDireccion(cliente.getDireccion());
        dto.setTelefono(cliente.getTelefono());


        return dto;
    }

    @Override
    public MessageData deleteCliente(long id) {
        Optional<Cliente> clienteExistente  = clienteRepository.findById(id);
        if (clienteExistente.isEmpty()) {
            return new MessageData(Boolean.FALSE, "El cliente no existe");
        }
        try {
            clienteRepository.deleteById(id);
        } catch (Exception e) {
            return new MessageData(Boolean.FALSE, "Ha ocurrido un error al eliminar el cliente");
        }

        return new MessageData(Boolean.TRUE, "Cliente eliminado definitivamente");
    }

}
