package com.sofka.backend.account.domain.repository;

import com.sofka.backend.account.domain.model.Cuenta;

import java.math.BigDecimal;
import java.util.Optional;

public interface ICuentaRepository {

    Cuenta save(Cuenta cuenta);

    Optional<Cuenta> findById(Long id);

    Optional<Cuenta> findByNumeroCuenta(String numeroCuenta);

    void deleteById(Long id);

     void inactivateById(Long id);

     Integer actualizarSaldo(Long id, BigDecimal nuevoSaldo);

    Optional<Cuenta> findByClienteId(Long id);

}
