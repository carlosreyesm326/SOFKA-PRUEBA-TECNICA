package com.sofka.backend.account.domain.service;

import com.sofka.backend.account.domain.dto.ActualizarCuentaRequest;
import com.sofka.backend.account.domain.dto.CuentaRequest;
import com.sofka.backend.account.domain.dto.MessageData;
import com.sofka.backend.account.domain.dto.MovimientoRequest;
import com.sofka.backend.account.domain.model.Cuenta;
import com.sofka.backend.account.domain.model.Movimiento;

import java.time.LocalDateTime;
import java.util.List;

public interface IMovimientoService {

    MessageData crear(MovimientoRequest request);

    Movimiento obtenerPorId(Long id);

    MessageData actualizar(Long id, MovimientoRequest request);

    MessageData eliminar(Long id);

    List<Movimiento> obtenerMovimientoPorCuentaAndRangoFechas(Long cuentaId, LocalDateTime fechaInicio, LocalDateTime fechaFin);


}
