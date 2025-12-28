package com.sofka.backend.account.domain.repository;

import com.sofka.backend.account.domain.model.Movimiento;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface IMovimientoRepository {

    Movimiento save(Movimiento movimiento);

    Optional<Movimiento> findById(Long id);
    void deleteById(Long id);

    List<Movimiento> findByCuentaIdAndRangoFechas(Long cuentaId, LocalDateTime fechaInicio, LocalDateTime fechaFin);

}
