package com.sofka.backend.customer.application.service;

import com.sofka.backend.customer.domain.dto.ClienteResponse;
import com.sofka.backend.customer.domain.dto.MessageData;
import com.sofka.backend.customer.domain.model.Cliente;
import com.sofka.backend.customer.domain.repository.IClienteRepository;
import com.sofka.backend.customer.domain.request.ClienteRequest;
import com.sofka.backend.customer.domain.request.ClienteUpdateRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ClienteService Tests")
class ClienteServiceTest {

    @Mock
    private IClienteRepository clienteRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private ClienteService clienteService;

    private ClienteRequest clienteRequest;
    private ClienteUpdateRequest clienteUpdateRequest;
    private Cliente cliente;

    @BeforeEach
    void setUp() {
        clienteRequest = new ClienteRequest();
        clienteRequest.setNombre("Carlos Reyes");
        clienteRequest.setGenero("M");
        clienteRequest.setEdad(30);
        clienteRequest.setDireccion("Calle 12-34-33");
        clienteRequest.setTelefono("3115922632");
        clienteRequest.setContrasena("password123");
        clienteRequest.setIdentificacion("1093797672");

        clienteUpdateRequest = new ClienteUpdateRequest();
        clienteUpdateRequest.setNombre("Carlos Reyes");
        clienteUpdateRequest.setGenero("M");
        clienteUpdateRequest.setEdad(31);
        clienteUpdateRequest.setDireccion("Calle 4 #12-22");
        clienteUpdateRequest.setTelefono("3115922632");
        clienteUpdateRequest.setContrasena("NuevaPass234");
        clienteUpdateRequest.setIdentificacion("1093797672");

        cliente = new Cliente();
        cliente.setId(1L);
        cliente.setNombre("Carlos Reyes");
        cliente.setGenero("M");
        cliente.setEdad(30);
        cliente.setDireccion("Calle 12-34-33");
        cliente.setTelefono("3115922632");
        cliente.setContrasena("aadfazda$34234aada");
        cliente.setIdentificacion("1093797672");
        cliente.setEstado(true);
    }


    @Test
    void testCreateCliente_Success() {
        when(clienteRepository.findByIdentificacion(anyString())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");
        when(clienteRepository.save(any(Cliente.class))).thenReturn(cliente);
        MessageData result = clienteService.createCliente(clienteRequest);
        assertTrue(result.getSuccess());
        assertEquals("Cliente registrado exitosamente", result.getMessage());
        verify(clienteRepository, times(1)).findByIdentificacion("1093797672");
        verify(passwordEncoder, times(1)).encode("password123");
        verify(clienteRepository, times(1)).save(any(Cliente.class));
    }

    @Test
    void testCreateCliente_ClienteAlreadyExists() {
        when(clienteRepository.findByIdentificacion(anyString())).thenReturn(Optional.of(cliente));
        MessageData result = clienteService.createCliente(clienteRequest);
        assertFalse(result.getSuccess());
        assertEquals("Ya existe un cliente registrado con este numero de identificación anterioridad", result.getMessage());
        verify(clienteRepository, times(1)).findByIdentificacion("1093797672");
        verify(clienteRepository, never()).save(any(Cliente.class));
    }

    @Test
    void testCreateCliente_SaveException() {
        when(clienteRepository.findByIdentificacion(anyString())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");
        when(clienteRepository.save(any(Cliente.class))).thenThrow(new RuntimeException("Database error"));
        MessageData result = clienteService.createCliente(clienteRequest);
        assertFalse(result.getSuccess());
        assertEquals("Ha ocurrido un error al registrar el cliente.", result.getMessage());
        verify(clienteRepository, times(1)).save(any(Cliente.class));
    }


    @Test
    void testUpdateCliente_Success() {
        when(clienteRepository.findByIdentificacion(anyString())).thenReturn(Optional.of(cliente));
        when(passwordEncoder.encode(anyString())).thenReturn("newEncodedPassword");
        when(clienteRepository.save(any(Cliente.class))).thenReturn(cliente);
        MessageData result = clienteService.uppdateCliente(clienteUpdateRequest);
        assertTrue(result.getSuccess());
        assertEquals("Cliente actualizado exitosamente", result.getMessage());
        verify(clienteRepository, times(1)).findByIdentificacion("1093797672");
        verify(passwordEncoder, times(1)).encode("NuevaPass234");
        verify(clienteRepository, times(1)).save(any(Cliente.class));
    }

    @Test
    void testUpdateCliente_WithoutPasswordChange() {
        clienteUpdateRequest.setContrasena(null);
        when(clienteRepository.findByIdentificacion(anyString())).thenReturn(Optional.of(cliente));
        when(clienteRepository.save(any(Cliente.class))).thenReturn(cliente);
        MessageData result = clienteService.uppdateCliente(clienteUpdateRequest);
        assertTrue(result.getSuccess());
        assertEquals("Cliente actualizado exitosamente", result.getMessage());
        verify(passwordEncoder, never()).encode(anyString());
        verify(clienteRepository, times(1)).save(any(Cliente.class));
    }

    @Test
    void testUpdateCliente_WithEmptyPassword() {
        clienteUpdateRequest.setContrasena("");
        when(clienteRepository.findByIdentificacion(anyString())).thenReturn(Optional.of(cliente));
        when(clienteRepository.save(any(Cliente.class))).thenReturn(cliente);
        MessageData result = clienteService.uppdateCliente(clienteUpdateRequest);
        assertTrue(result.getSuccess());
        verify(passwordEncoder, never()).encode(anyString());
    }

    @Test
    void testUpdateCliente_ClienteNotFound() {
        when(clienteRepository.findByIdentificacion(anyString())).thenReturn(Optional.empty());
        MessageData result = clienteService.uppdateCliente(clienteUpdateRequest);
        assertFalse(result.getSuccess());
        assertEquals("No existe un cliente con esta identificación", result.getMessage());
        verify(clienteRepository, times(1)).findByIdentificacion("1093797672");
        verify(clienteRepository, never()).save(any(Cliente.class));
    }

    @Test
    void testUpdateCliente_SaveException() {
        when(clienteRepository.findByIdentificacion(anyString())).thenReturn(Optional.of(cliente));
        when(passwordEncoder.encode(anyString())).thenReturn("newEncodedPassword");
        when(clienteRepository.save(any(Cliente.class))).thenThrow(new RuntimeException("Database error"));
        MessageData result = clienteService.uppdateCliente(clienteUpdateRequest);
        assertFalse(result.getSuccess());
        assertEquals("Ha ocurrido un error al actualizar el cliente.", result.getMessage());
    }


    @Test
    void testFindById_Success() {
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        ClienteResponse result = clienteService.findById(1L);
        assertNotNull(result);
        assertEquals("Carlos Reyes", result.getNombre());
        assertEquals("1093797672", result.getIdentificacion());
        verify(clienteRepository, times(1)).findById(1L);
    }

    @Test
    void testFindById_NotFound() {
        when(clienteRepository.findById(1L)).thenReturn(Optional.empty());
        ClienteResponse result = clienteService.findById(1L);
        assertNull(result);
        verify(clienteRepository, times(1)).findById(1L);
    }


    @Test
    void testDeleteCliente_Success() {
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        doNothing().when(clienteRepository).deleteById(1L);
        MessageData result = clienteService.deleteCliente(1L);
        assertTrue(result.getSuccess());
        assertEquals("Cliente eliminado definitivamente", result.getMessage());
        verify(clienteRepository, times(1)).findById(1L);
        verify(clienteRepository, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteCliente_ClienteNotFound() {
        when(clienteRepository.findById(1L)).thenReturn(Optional.empty());
        MessageData result = clienteService.deleteCliente(1L);
        assertFalse(result.getSuccess());
        assertEquals("El cliente no existe", result.getMessage());
        verify(clienteRepository, times(1)).findById(1L);
        verify(clienteRepository, never()).deleteById(anyLong());
    }

    @Test
    void testDeleteCliente_DeleteException() {
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        doThrow(new RuntimeException("Database error")).when(clienteRepository).deleteById(1L);
        MessageData result = clienteService.deleteCliente(1L);
        assertFalse(result.getSuccess());
        assertEquals("Ha ocurrido un error al eliminar el cliente", result.getMessage());
        verify(clienteRepository, times(1)).deleteById(1L);
    }
}