package com.sofka.backend.account.domain.service;

import com.sofka.backend.account.domain.dto.ReporteResponse;

import java.time.LocalDate;
import java.util.List;

public interface IReportesServices {

    public ReporteResponse generarReportePorRangoFechas(
            LocalDate fechaInicio,
            LocalDate fechaFin, Long clienteId);

}
