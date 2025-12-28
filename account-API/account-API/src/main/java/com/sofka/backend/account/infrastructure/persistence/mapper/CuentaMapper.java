package com.sofka.backend.account.infrastructure.persistence.mapper;


import com.sofka.backend.account.domain.model.Cuenta;
import com.sofka.backend.account.infrastructure.persistence.entity.CuentaEntity;
import org.springframework.stereotype.Component;

@Component
public class CuentaMapper {

    public Cuenta toModel(CuentaEntity entity) {
        if (entity == null){
            return null;
        }

        Cuenta cuenta = new Cuenta();
        cuenta.setNumeroCuenta(entity.getNumeroCuenta());
        cuenta.setId(entity.getId());
        cuenta.setEstado(entity.getEstado());
        cuenta.setClienteId(entity.getClienteId());
        cuenta.setSaldoInicial(entity.getSaldoInicial());
        cuenta.setTipoCuenta(entity.getTipoCuenta());

        return cuenta;

    }

    public CuentaEntity toEntity(Cuenta model) {
        if (model == null){
            return null;
        }

        CuentaEntity cuentaEntity = new CuentaEntity();
        cuentaEntity.setNumeroCuenta(model.getNumeroCuenta());
        cuentaEntity.setId(model.getId());
        cuentaEntity.setEstado(model.getEstado());
        cuentaEntity.setClienteId(model.getClienteId());
        cuentaEntity.setSaldoInicial(model.getSaldoInicial());
        cuentaEntity.setTipoCuenta(model.getTipoCuenta());

        return cuentaEntity;

    }

    public void updateEntity(CuentaEntity entity, Cuenta cuenta) {

        entity.setNumeroCuenta(cuenta.getNumeroCuenta());
        entity.setSaldoInicial(cuenta.getSaldoInicial());
        entity.setEstado(cuenta.getEstado());
        entity.setTipoCuenta(cuenta.getTipoCuenta());
        entity.setClienteId(cuenta.getClienteId());
        entity.setId(cuenta.getId());

    }
}
