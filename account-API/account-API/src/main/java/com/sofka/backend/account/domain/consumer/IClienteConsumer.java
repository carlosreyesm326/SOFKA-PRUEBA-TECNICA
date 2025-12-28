package com.sofka.backend.account.domain.consumer;

import com.sofka.backend.account.domain.dto.ClienteDto;

public interface IClienteConsumer {

    ClienteDto getClienteById(Long id);


}
