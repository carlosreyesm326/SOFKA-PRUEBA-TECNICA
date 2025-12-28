package com.sofka.backend.account.application.service;

import com.sofka.backend.account.domain.consumer.IClienteConsumer;
import com.sofka.backend.account.domain.dto.ActualizarCuentaRequest;
import com.sofka.backend.account.domain.dto.ClienteDto;
import com.sofka.backend.account.domain.dto.CuentaRequest;
import com.sofka.backend.account.domain.dto.MessageData;
import com.sofka.backend.account.domain.exception.ClienteNotFoundException;
import com.sofka.backend.account.domain.exception.ClienteServiceException;
import com.sofka.backend.account.domain.exception.CuentaNotFoundException;
import com.sofka.backend.account.domain.model.Cuenta;
import com.sofka.backend.account.domain.repository.ICuentaRepository;
import com.sofka.backend.account.domain.service.ICuentaService;
import com.sofka.backend.account.domain.util.TipoCuentaEnum;
import lombok.AllArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;

@AllArgsConstructor
public class CuentaService implements ICuentaService {


    private ICuentaRepository cuentaRepository;

    private IClienteConsumer clienteConsumer;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public MessageData crear(CuentaRequest request) {

        ClienteDto cliente;
        try {
            cliente = clienteConsumer.getClienteById(request.getClienteId());
        } catch (ClienteNotFoundException e) {
            return new MessageData(Boolean.FALSE, e.getMessage());
        } catch (ClienteServiceException e) {
            return new MessageData(Boolean.FALSE, "Error al validar la cuenta, " + e.getMessage());
        }

        Cuenta cuenta = new Cuenta();

        TipoCuentaEnum tipoCuentaEnum = TipoCuentaEnum.fromCodigo(request.getTipoCuenta());

        String numeroCuenta = generarNumeroCuenta(
                cliente.getIdentificacion(),
                tipoCuentaEnum
        );

        cuenta.setNumeroCuenta(numeroCuenta);
        cuenta.setTipoCuenta(tipoCuentaEnum.getNombre());
        cuenta.setEstado(Boolean.TRUE);
        cuenta.setSaldoInicial(request.getSaldoInicial());
        cuenta.setClienteId(cliente.getId());

        try {
            Cuenta cuentaRegistrada = cuentaRepository.save(cuenta);
            return new MessageData(Boolean.TRUE, "Cuenta registrada exitosamente");
        } catch (Exception e) {
            return new MessageData(Boolean.FALSE, "Ha ocurrido un error al registrar la cuenta");
        }
    }

    @Override
    public Cuenta obtenerPorId(Long id) {
        Optional<Cuenta> cuenta = cuentaRepository.findById(id);

        if (cuenta.isEmpty()) {
            throw new CuentaNotFoundException("Cuenta no encontrada");
        }

        return cuenta.get();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MessageData actualizar(Long id, ActualizarCuentaRequest request) {
        Cuenta cuenta;
        try {
            cuenta = obtenerPorId(id);
        } catch (CuentaNotFoundException e) {
            return new MessageData(Boolean.FALSE, e.getMessage());
        }

        if (request.getTipoCuenta() != null && !request.getTipoCuenta().isEmpty()) {
            try {
                TipoCuentaEnum tipoCuentaEnum = TipoCuentaEnum.fromCodigo(request.getTipoCuenta());
                cuenta.setTipoCuenta(tipoCuentaEnum.getNombre());
            } catch (IllegalArgumentException e) {
                return new MessageData(Boolean.FALSE, "Tipo de cuenta no válido");
            }
        }

        if (request.getEstado() != null) {
            cuenta.setEstado(request.getEstado());
        }

        if (request.getSaldoInicial() != null) {
            if (request.getSaldoInicial().compareTo(BigDecimal.ZERO) < 0) {
                return new MessageData(Boolean.FALSE, "El saldo no puede ser negativo");
            }
            cuenta.setSaldoInicial(request.getSaldoInicial());
        }

        try {
            cuentaRepository.save(cuenta);
            return new MessageData(Boolean.TRUE, "Cuenta actualizada exitosamente");
        } catch (Exception e) {
            return new MessageData(Boolean.FALSE, "Ha ocurrido un error al actualizar la cuenta");
        }
    }

    @Override
    public MessageData eliminar(Long id) {
        Optional<Cuenta> cuentaExistente  = cuentaRepository.findById(id);
        if (cuentaExistente.isEmpty()) {
            return new MessageData(Boolean.FALSE, "La cuenta no existe");
        }
        try {
            cuentaRepository.deleteById(id);
        } catch (Exception e) {
            return new MessageData(Boolean.FALSE, "Ha ocurrido un error al eliminar la cuenta");
        }

        return new MessageData(Boolean.TRUE, "cuenta eliminado definitivamente");

    }

    @Override
    public MessageData actualizarSaldo(Long id, BigDecimal nuevoSaldo) {
        Integer rowsUpdated = cuentaRepository.actualizarSaldo(id,nuevoSaldo);
        if (rowsUpdated.equals(0)) {
            return new MessageData(Boolean.FALSE, "Cuenta con ID " + id + " no encontrada");
        } else {
            return new MessageData(Boolean.TRUE, "Saldo actualizado correctamente a " + nuevoSaldo);
        }


    }

    @Override
    public Cuenta obtenerPorClienteId(Long id) {
        Optional<Cuenta> cuenta = cuentaRepository.findByClienteId(id);

        if (cuenta.isEmpty()) {
            throw new CuentaNotFoundException("Cuenta no encontrada");
        }

        return cuenta.get();
    }

    private String generarNumeroCuenta(String numeroDocumento, TipoCuentaEnum tipoCuenta) {
        String codigo = tipoCuenta.getCodigo();

        String doc = numeroDocumento.length() >= 6
                ? numeroDocumento.substring(numeroDocumento.length() - 6)
                : String.format("%06d", Long.parseLong(numeroDocumento));

        String timestamp = String.valueOf(System.currentTimeMillis());
        String ultimos8 = timestamp.substring(timestamp.length() - 8);
        return codigo + doc + ultimos8;

    }


    }
