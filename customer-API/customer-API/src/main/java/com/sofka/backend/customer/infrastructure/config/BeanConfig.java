package com.sofka.backend.customer.infrastructure.config;

import com.sofka.backend.customer.application.service.ClienteService;
import com.sofka.backend.customer.domain.service.IClienteService;
import com.sofka.backend.customer.infrastructure.persistence.repository.ClienteRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class BeanConfig {

    @Bean
    public IClienteService clienteService(
            ClienteRepository clienteRepository,
            PasswordEncoder passwordEncoder
    ) {
        return new ClienteService(clienteRepository, passwordEncoder);
    }
}
