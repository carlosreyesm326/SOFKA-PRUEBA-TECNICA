package com.sofka.backend.customer.domain.service;

import com.sofka.backend.customer.domain.dto.ClienteResponse;
import com.sofka.backend.customer.domain.dto.MessageData;
import com.sofka.backend.customer.domain.model.Cliente;
import com.sofka.backend.customer.domain.request.ClienteRequest;
import com.sofka.backend.customer.domain.request.ClienteUpdateRequest;

public interface IClienteService {


    MessageData createCliente(ClienteRequest request);

    MessageData uppdateCliente(ClienteUpdateRequest request);

    ClienteResponse findById(long Id);

    MessageData deleteCliente(long Id);

}
