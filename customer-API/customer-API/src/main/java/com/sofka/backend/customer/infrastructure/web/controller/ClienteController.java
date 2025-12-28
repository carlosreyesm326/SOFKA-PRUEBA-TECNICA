package com.sofka.backend.customer.infrastructure.web.controller;


import com.sofka.backend.customer.domain.dto.ClienteResponse;
import com.sofka.backend.customer.domain.dto.MessageData;
import com.sofka.backend.customer.domain.model.Cliente;
import com.sofka.backend.customer.domain.request.ClienteRequest;
import com.sofka.backend.customer.domain.request.ClienteUpdateRequest;
import com.sofka.backend.customer.domain.service.IClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private IClienteService clienteService;

    @PostMapping
    public ResponseEntity<MessageData> createCliente(
            @RequestBody ClienteRequest request) {

        MessageData response = clienteService.createCliente(request);

        if (!response.getSuccess()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(response);
        }

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    @PutMapping
    public ResponseEntity<MessageData> updateCliente(
            @RequestBody ClienteUpdateRequest request) {

        MessageData response = clienteService.uppdateCliente(request);

        if (!response.getSuccess()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(response);
        }

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponse> findById(@PathVariable Long id) {

        ClienteResponse cliente = clienteService.findById(id);
        return ResponseEntity.ok(cliente);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<MessageData> deleteCliente(@PathVariable Long id) {

        MessageData response = clienteService.deleteCliente(id);

        if (!response.getSuccess()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(response);
        }

        return ResponseEntity.ok(response);
    }




}
