package com.sofka.backend.account.domain.exception;

import org.springframework.web.client.ResourceAccessException;

public class ClienteServiceException extends RuntimeException {

    public ClienteServiceException(String message) {
        super(message);
    }

    public ClienteServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
