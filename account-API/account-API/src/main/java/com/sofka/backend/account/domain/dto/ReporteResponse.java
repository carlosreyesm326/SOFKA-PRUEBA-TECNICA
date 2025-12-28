package com.sofka.backend.account.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReporteResponse {

    private Long cuentaId;
    private String numeroCuenta;
    private String tipoCuenta;
    private String documento;
    private String nombreCliente;
    private BigDecimal saldoFinal;
    private List<MovimientoReporteDTO> movimientos;
    private Integer cantidadMovimientos;

}
