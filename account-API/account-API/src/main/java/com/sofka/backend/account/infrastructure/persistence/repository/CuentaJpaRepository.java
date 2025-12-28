package com.sofka.backend.account.infrastructure.persistence.repository;

import com.sofka.backend.account.infrastructure.persistence.entity.CuentaEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface CuentaJpaRepository extends JpaRepository<CuentaEntity,Long> {

    Optional<CuentaEntity> findByNumeroCuenta(String numeroCuenta);

    @Modifying
    @Transactional
    @Query("UPDATE CuentaEntity c SET c.saldoInicial = :nuevoSaldo WHERE c.id = :id")
    Integer updateNuevoSaldo(@Param("id") Long id, @Param("nuevoSaldo") BigDecimal nuevoSaldo);


    Optional<CuentaEntity> findByclienteId(Long clienteId);


}
