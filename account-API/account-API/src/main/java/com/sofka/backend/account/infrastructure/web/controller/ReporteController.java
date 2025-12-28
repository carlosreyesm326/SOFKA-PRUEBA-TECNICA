package com.sofka.backend.account.infrastructure.web.controller;

import com.sofka.backend.account.domain.dto.ReporteResponse;
import com.sofka.backend.account.domain.exception.ClienteNotFoundException;
import com.sofka.backend.account.domain.exception.ClienteServiceException;
import com.sofka.backend.account.domain.exception.CuentaNotFoundException;
import com.sofka.backend.account.domain.model.Cuenta;
import com.sofka.backend.account.domain.service.IReportesServices;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.Date;

@RestController
@RequestMapping("/api/reportes")
@Tag(name = "Reportes", description = "API para gestión de reportes")
public class ReporteController {

    @Autowired
    private IReportesServices reportesServices;

    @GetMapping()
    public ResponseEntity<ReporteResponse> reportesCuentas(
            @RequestParam(required = true) LocalDate fechaInicio,
            @RequestParam(required = true) LocalDate fechaFin ,
            @RequestParam(required = true) Long clienteId
    ) {
        try {
            ReporteResponse response = reportesServices.generarReportePorRangoFechas(fechaInicio,fechaFin,clienteId);
            return ResponseEntity.ok(response);
        } catch (CuentaNotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (ClienteNotFoundException e) {
            return ResponseEntity.notFound().build();
        }catch (ClienteServiceException e) {
            return ResponseEntity.notFound().build();
        }
        catch (Exception e){
            return ResponseEntity.internalServerError().build();

        }
    }


}
