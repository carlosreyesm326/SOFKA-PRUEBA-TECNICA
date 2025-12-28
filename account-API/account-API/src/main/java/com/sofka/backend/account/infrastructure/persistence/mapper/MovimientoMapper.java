package com.sofka.backend.account.infrastructure.persistence.mapper;

import com.sofka.backend.account.domain.model.Cuenta;
import com.sofka.backend.account.domain.model.Movimiento;
import com.sofka.backend.account.infrastructure.persistence.entity.CuentaEntity;
import com.sofka.backend.account.infrastructure.persistence.entity.MovimientoEntity;
import org.springframework.stereotype.Component;

@Component
public class MovimientoMapper {

    public Movimiento toModel(MovimientoEntity entity) {

        if (entity==null){
            return null;
        }

        Movimiento movimiento = new Movimiento();
        movimiento.setTipoMovimiento(entity.getTipoMovimiento());
        movimiento.setId(entity.getId());
        movimiento.setFecha(entity.getFecha());
        movimiento.setValor(entity.getValor());
        movimiento.setCuentaId(entity.getCuenta().getId());
        return movimiento;
    }

    public MovimientoEntity toEntity(Movimiento model) {

        if (model==null){
            return null;
        }

        MovimientoEntity movimientoEntity = new MovimientoEntity();
        movimientoEntity.setTipoMovimiento(model.getTipoMovimiento());
        movimientoEntity.setId(model.getId());
        movimientoEntity.setFecha(model.getFecha());
        movimientoEntity.setValor(model.getValor());
        movimientoEntity.setSaldo(model.getSaldo());

        return movimientoEntity;
    }


}
