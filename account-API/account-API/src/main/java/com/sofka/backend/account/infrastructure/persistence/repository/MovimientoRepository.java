package com.sofka.backend.account.infrastructure.persistence.repository;


import com.sofka.backend.account.domain.model.Movimiento;
import com.sofka.backend.account.domain.repository.IMovimientoRepository;
import com.sofka.backend.account.infrastructure.persistence.entity.CuentaEntity;
import com.sofka.backend.account.infrastructure.persistence.entity.MovimientoEntity;
import com.sofka.backend.account.infrastructure.persistence.mapper.MovimientoMapper;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class MovimientoRepository implements IMovimientoRepository {

    @Autowired
    private MovimientoJpaRepository movimientoJpaRepository;

    @Autowired
    private MovimientoMapper movimientoMapper;

    @Autowired
    private EntityManager entityManager;

    @Override
    public Movimiento save(Movimiento movimiento) {

        MovimientoEntity entity = movimientoMapper.toEntity(movimiento);
        entity.setCuenta(entityManager.getReference(CuentaEntity.class, movimiento.getCuentaId()));

        MovimientoEntity entityUpdated = movimientoJpaRepository.save(entity);

        return movimientoMapper.toModel(entityUpdated);

    }

    @Override
    public Optional<Movimiento> findById(Long id) {
        Optional<MovimientoEntity> clienteEntityOptional = movimientoJpaRepository.findById(id);
        return clienteEntityOptional.map(movimientoEntity -> movimientoMapper.toModel(movimientoEntity));
    }

    @Override
    public void deleteById(Long id) {
            movimientoJpaRepository.deleteById(id);
    }

    @Override
    public List<Movimiento> findByCuentaIdAndRangoFechas(Long cuentaId, LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        List<MovimientoEntity> entities = movimientoJpaRepository.getAllBetWeenFechas(cuentaId,fechaInicio,fechaFin);

        return entities.stream()
                .map(movimientoMapper::toModel)
                .toList();
    }


}
