package com.sofka.backend.account.application.service;

import com.sofka.backend.account.domain.consumer.IClienteConsumer;
import com.sofka.backend.account.domain.dto.ClienteDto;
import com.sofka.backend.account.domain.dto.MessageData;
import com.sofka.backend.account.domain.dto.MovimientoReporteDTO;
import com.sofka.backend.account.domain.dto.ReporteResponse;
import com.sofka.backend.account.domain.exception.ClienteNotFoundException;
import com.sofka.backend.account.domain.exception.ClienteServiceException;
import com.sofka.backend.account.domain.model.Cuenta;
import com.sofka.backend.account.domain.model.Movimiento;
import com.sofka.backend.account.domain.service.ICuentaService;
import com.sofka.backend.account.domain.service.IMovimientoService;
import com.sofka.backend.account.domain.service.IReportesServices;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@AllArgsConstructor
public class ReportesServices implements IReportesServices {

    private ICuentaService cuentaService;

    private IMovimientoService movimientoService;

    private IClienteConsumer clienteConsumer;


    @Override
    public ReporteResponse generarReportePorRangoFechas(LocalDate fechaInicio, LocalDate fechaFin, Long clienteId) {
        ReporteResponse response = new ReporteResponse();
        ClienteDto cliente;
        try {
            cliente = clienteConsumer.getClienteById(clienteId);
        } catch (ClienteNotFoundException e) {
            throw new ClienteNotFoundException(" No se ha encontrado el cliente ");
        } catch (ClienteServiceException e) {
            throw  new ClienteServiceException("Error en la consulta del cliente");
        }

        Cuenta cuentaCliente = cuentaService.obtenerPorClienteId(clienteId);

        LocalDateTime fechaInicioTime = fechaInicio.atStartOfDay();
        LocalDateTime fechaFinTime = fechaFin.atTime(LocalTime.MAX);

        List<Movimiento> movimientos = movimientoService.obtenerMovimientoPorCuentaAndRangoFechas(cuentaCliente.getId(),fechaInicioTime, fechaFinTime);

        List<MovimientoReporteDTO> reporteMovimientos = movimientos.stream()
                .map(mov -> new MovimientoReporteDTO(
                        mov.getId(),
                        mov.getFecha(),
                        mov.getTipoMovimiento(),
                        mov.getValor(),
                        mov.getSaldo()
                ))
                .toList();


        response.setMovimientos(reporteMovimientos);
        response.setCuentaId(cuentaCliente.getId());
        response.setSaldoFinal(cuentaCliente.getSaldoInicial());
        response.setNombreCliente(cliente.getNombre());
        response.setTipoCuenta(cuentaCliente.getTipoCuenta());
        response.setCantidadMovimientos(reporteMovimientos.size());
        response.setDocumento(cliente.getIdentificacion());
        response.setNumeroCuenta(cuentaCliente.getNumeroCuenta());

        return response;


    }
}
