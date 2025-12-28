package com.sofka.backend.account.application.service;

import com.sofka.backend.account.domain.dto.ActualizarCuentaRequest;
import com.sofka.backend.account.domain.dto.MessageData;
import com.sofka.backend.account.domain.dto.MovimientoRequest;
import com.sofka.backend.account.domain.exception.ClienteNotFoundException;
import com.sofka.backend.account.domain.exception.CuentaNotFoundException;
import com.sofka.backend.account.domain.exception.MovimientoNotFoundException;
import com.sofka.backend.account.domain.model.Cuenta;
import com.sofka.backend.account.domain.model.Movimiento;
import com.sofka.backend.account.domain.repository.IMovimientoRepository;
import com.sofka.backend.account.domain.service.ICuentaService;
import com.sofka.backend.account.domain.service.IMovimientoService;
import com.sofka.backend.account.domain.util.TipoMovimientoEnum;
import lombok.AllArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@AllArgsConstructor
public class MovimientoService implements IMovimientoService {


    private IMovimientoRepository movimientoRespository;

    private ICuentaService cuentaService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MessageData crear(MovimientoRequest request) {
        Movimiento movimiento = new Movimiento();
        TipoMovimientoEnum tipoMovimientoEnum = TipoMovimientoEnum.fromCodigo(request.getTipoMovimiento());
        if (tipoMovimientoEnum==null){
            return new MessageData(Boolean.FALSE,"Tipo de movimiento no permitido.");
        }
        movimiento.setTipoMovimiento(tipoMovimientoEnum.getNombre());
        movimiento.setFecha(LocalDateTime.now());
        movimiento.setValor(request.getValor().abs());

        try{
            Cuenta cuenta = cuentaService.obtenerPorId(request.getCuentaId());
            movimiento.setCuentaId(cuenta.getId());
            BigDecimal saldoActual = cuenta.getSaldoInicial();
            BigDecimal valor = request.getValor().abs();
            if (tipoMovimientoEnum == TipoMovimientoEnum.INGRESO) {
                saldoActual = saldoActual.add(valor);
            }
            if (tipoMovimientoEnum == TipoMovimientoEnum.EGRESO) {
                if (saldoActual.compareTo(valor) < 0) {
                    return new MessageData(Boolean.FALSE, "SALDO INSUFICIENTE");
                }
                saldoActual = saldoActual.subtract(valor);
            }
            cuenta.setSaldoInicial(saldoActual);
            movimiento.setSaldo(saldoActual);

            MessageData messageData = cuentaService.actualizarSaldo(cuenta.getId(), saldoActual);
            if (!messageData.getSuccess()){
                return new MessageData(Boolean.FALSE, "Error al actualizar el saldo de la cuenta");
            }

        }catch (CuentaNotFoundException e){
            return new MessageData(Boolean.FALSE,"No existe la cuenta.");
        }

        Movimiento mv = movimientoRespository.save(movimiento);

        return new MessageData(Boolean.TRUE, "Movimiento creado correctamente");
    }



    @Override
    public Movimiento obtenerPorId(Long id) {
        Optional<Movimiento> movimiento = movimientoRespository.findById(id);

        if (movimiento.isEmpty()) {
            throw new MovimientoNotFoundException("Movimiento no encontrado.");
        }

        return movimiento.get();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MessageData actualizar(Long id, MovimientoRequest request) {

        Optional<Movimiento> movimientoOpt = movimientoRespository.findById(id);
        if (movimientoOpt.isEmpty()) {
            return new MessageData(Boolean.FALSE, "No se encontró el movimiento a editar");
        }

        Movimiento movimiento = movimientoOpt.get();
        TipoMovimientoEnum tipoMovimientoRequestEnum = TipoMovimientoEnum.fromCodigo(request.getTipoMovimiento());
        TipoMovimientoEnum tipoMovimientoRegistroEnum = TipoMovimientoEnum.fromName(movimiento.getTipoMovimiento());

        if (tipoMovimientoRequestEnum == null) {
            return new MessageData(Boolean.FALSE, "Tipo de movimiento no permitido.");
        }

        try {
            Cuenta cuentaAntigua = cuentaService.obtenerPorId(movimiento.getCuentaId());
            Cuenta cuentaNueva = cuentaService.obtenerPorId(request.getCuentaId());

            BigDecimal valorAntiguo = movimiento.getValor().abs();
            BigDecimal valorNuevo = request.getValor().abs();

            if (!movimiento.getCuentaId().equals(request.getCuentaId())) {

                BigDecimal saldoAntiguo = cuentaAntigua.getSaldoInicial();
                if (tipoMovimientoRegistroEnum == TipoMovimientoEnum.INGRESO) {
                    saldoAntiguo = saldoAntiguo.subtract(valorAntiguo);
                } else if (tipoMovimientoRegistroEnum == TipoMovimientoEnum.EGRESO) {
                    saldoAntiguo = saldoAntiguo.add(valorAntiguo);
                }
                cuentaService.actualizarSaldo(cuentaAntigua.getId(), saldoAntiguo);

                BigDecimal saldoNuevo = cuentaNueva.getSaldoInicial();
                if (tipoMovimientoRequestEnum == TipoMovimientoEnum.INGRESO) {
                    saldoNuevo = saldoNuevo.add(valorNuevo);
                } else if (tipoMovimientoRequestEnum == TipoMovimientoEnum.EGRESO) {
                    if (saldoNuevo.compareTo(valorNuevo) < 0) {
                        return new MessageData(Boolean.FALSE, "Saldo insuficiente en la cuenta nueva");
                    }
                    saldoNuevo = saldoNuevo.subtract(valorNuevo);
                }
                movimiento.setSaldo(saldoNuevo);
                cuentaService.actualizarSaldo(cuentaNueva.getId(), saldoNuevo);

            } else {
                BigDecimal saldoActual = cuentaAntigua.getSaldoInicial();

                if (tipoMovimientoRegistroEnum == TipoMovimientoEnum.INGRESO) {
                    saldoActual = saldoActual.subtract(valorAntiguo);
                } else if (tipoMovimientoRegistroEnum == TipoMovimientoEnum.EGRESO) {
                    saldoActual = saldoActual.add(valorAntiguo);
                }

                if (tipoMovimientoRequestEnum == TipoMovimientoEnum.INGRESO) {
                    saldoActual = saldoActual.add(valorNuevo);
                } else if (tipoMovimientoRequestEnum == TipoMovimientoEnum.EGRESO) {
                    if (saldoActual.compareTo(valorNuevo) < 0) {
                        return new MessageData(Boolean.FALSE, "Saldo insuficiente para realizar el ajuste");
                    }
                    saldoActual = saldoActual.subtract(valorNuevo);
                }
                movimiento.setSaldo(saldoActual);
                cuentaService.actualizarSaldo(cuentaAntigua.getId(), saldoActual);
            }

            movimiento.setCuentaId(request.getCuentaId());
            movimiento.setTipoMovimiento(tipoMovimientoRequestEnum.getNombre());
            movimiento.setValor(valorNuevo);

            Cuenta cuentaFinal = cuentaService.obtenerPorId(request.getCuentaId());
            //movimiento.setSaldo(cuentaFinal.getSaldoInicial());

            movimientoRespository.save(movimiento);

            return new MessageData(Boolean.TRUE, "Movimiento actualizado correctamente");

        } catch (CuentaNotFoundException e) {
            return new MessageData(Boolean.FALSE, "No se encontró la cuenta especificada");
        } catch (Exception e) {
            return new MessageData(Boolean.FALSE, "Error al actualizar el movimiento: " + e.getMessage());
        }
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public MessageData eliminar(Long id) {
        Optional<Movimiento> movimientoExistente  = movimientoRespository.findById(id);
        if (movimientoExistente.isEmpty()) {
            return new MessageData(Boolean.FALSE, "El movimiento no existe");
        }
        try {
            movimientoRespository.deleteById(id);
        } catch (Exception e) {
            return new MessageData(Boolean.FALSE, "Ha ocurrido un error al eliminar la cuenta");
        }

        return new MessageData(Boolean.TRUE, "Movimiento eliminado definitivamente");
    }

    @Override
    public List<Movimiento> obtenerMovimientoPorCuentaAndRangoFechas(Long cuentaId, LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        List<Movimiento> movimientos = movimientoRespository.findByCuentaIdAndRangoFechas(cuentaId,fechaInicio,fechaFin);
        return movimientos;
    }
}
