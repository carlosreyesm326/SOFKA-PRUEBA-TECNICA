package com.sofka.backend.account.domain.service;

import com.sofka.backend.account.domain.dto.ActualizarCuentaRequest;
import com.sofka.backend.account.domain.dto.CuentaRequest;
import com.sofka.backend.account.domain.dto.MessageData;
import com.sofka.backend.account.domain.model.Cuenta;

import java.math.BigDecimal;
import java.util.List;

public interface ICuentaService {


    MessageData crear(CuentaRequest request);

    Cuenta obtenerPorId(Long id);

    MessageData actualizar(Long id, ActualizarCuentaRequest request);

    MessageData eliminar(Long id);

    MessageData actualizarSaldo(Long id, BigDecimal nuevoSaldo);

    Cuenta obtenerPorClienteId(Long id);


}
