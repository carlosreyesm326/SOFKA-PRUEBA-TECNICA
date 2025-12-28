package com.sofka.backend.account.infrastructure.persistence.repository;

import com.sofka.backend.account.infrastructure.persistence.entity.CuentaEntity;
import com.sofka.backend.account.infrastructure.persistence.entity.MovimientoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface MovimientoJpaRepository extends JpaRepository<MovimientoEntity, Long> {


    @Query("""
                SELECT m FROM MovimientoEntity m
                JOIN m.cuenta c
                WHERE (:cuentaId IS NULL OR c.id = :cuentaId)
                  AND m.fecha BETWEEN :fechaInicio AND :fechaFin
                ORDER BY c.id ASC, m.fecha ASC
            """)
    List<MovimientoEntity> getAllBetWeenFechas(
            @Param("cuentaId") Long cuentaId,
            @Param("fechaInicio") LocalDateTime fechaInicio,
            @Param("fechaFin") LocalDateTime fechaFin);
}
