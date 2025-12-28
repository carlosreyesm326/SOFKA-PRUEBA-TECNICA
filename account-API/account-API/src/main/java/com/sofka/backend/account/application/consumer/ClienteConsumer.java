package com.sofka.backend.account.application.consumer;

import com.sofka.backend.account.domain.consumer.IClienteConsumer;
import com.sofka.backend.account.domain.dto.ClienteDto;
import com.sofka.backend.account.domain.exception.ClienteNotFoundException;
import com.sofka.backend.account.domain.exception.ClienteServiceException;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@AllArgsConstructor
public class ClienteConsumer implements IClienteConsumer {

    private final RestTemplate restTemplate;

    @Override
    public ClienteDto getClienteById(Long id) {

        String url = "http://localhost:8080/clientes/{id}";

        try {
            ResponseEntity<ClienteDto> response = restTemplate.getForEntity(
                    url,
                    ClienteDto.class,
                    id
            );

            return Optional.ofNullable(response.getBody())
                    .orElseThrow(() -> new ClienteServiceException(
                            "Respuesta vacía del servicio de clientes"
                    ));

        } catch (HttpClientErrorException.NotFound e) {
            throw new ClienteNotFoundException(
                    String.format("Cliente con ID %d no encontrado", id)
            );

        } catch (HttpClientErrorException e) {
            throw new ClienteServiceException(
                    String.format("Error al consultar el cliente: %s", e.getStatusCode()),
                    e
            );

        } catch (HttpServerErrorException e) {
            throw new ClienteServiceException(
                    "El servicio de clientes no está disponible temporalmente",
                    e
            );

        } catch (ResourceAccessException e) {
            throw new ClienteServiceException(
                    "No se pudo establecer conexión con el servicio de clientes",
                    e
            );
        }
    }


}
