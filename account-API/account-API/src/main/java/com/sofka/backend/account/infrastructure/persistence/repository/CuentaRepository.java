package com.sofka.backend.account.infrastructure.persistence.repository;

import com.sofka.backend.account.domain.model.Cuenta;
import com.sofka.backend.account.domain.repository.ICuentaRepository;
import com.sofka.backend.account.infrastructure.persistence.entity.CuentaEntity;
import com.sofka.backend.account.infrastructure.persistence.mapper.CuentaMapper;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;

@Repository
public class CuentaRepository implements ICuentaRepository {

    @Autowired
    private CuentaJpaRepository cuentaJpaRepository;

    @Autowired
    private CuentaMapper cuentaMapper;

    @Override
    public Cuenta save(Cuenta cuenta) {
        CuentaEntity entity;

        if (cuenta.getId() != null) {
            entity = cuentaJpaRepository.findById(cuenta.getId())
                    .orElseThrow(() ->
                            new RuntimeException("Cliente no encontrado"));

            cuentaMapper.updateEntity(entity, cuenta);

        } else {
            entity = cuentaMapper.toEntity(cuenta);
        }

        entity = cuentaJpaRepository.save(entity);
        return cuentaMapper.toModel(entity);
    }

    @Override
    public Optional<Cuenta> findById(Long id) {

        return cuentaJpaRepository.findById(id)
                .map(cuentaMapper::toModel);
    }

    @Override
    public Optional<Cuenta> findByNumeroCuenta(String numeroCuenta) {
        return cuentaJpaRepository.findByNumeroCuenta(numeroCuenta)
                .map(cuentaMapper::toModel);
    }

    @Override
    public void deleteById(Long id) {
        cuentaJpaRepository.deleteById(id);
    }

    @Override
    public void inactivateById(Long id) {

        CuentaEntity entity = cuentaJpaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));

        entity.setEstado(Boolean.FALSE);

        cuentaJpaRepository.save(entity);
    }

    @Override
    public Integer actualizarSaldo(Long id, BigDecimal nuevoSaldo) {
        return cuentaJpaRepository.updateNuevoSaldo(id,nuevoSaldo);
    }

    @Override
    public Optional<Cuenta> findByClienteId(Long id) {
        return   cuentaJpaRepository.findByclienteId(id)
                .map(cuentaMapper::toModel);
    }


}
