package com.sofka.backend.account.infrastructure.web.controller;

import com.sofka.backend.account.domain.dto.ActualizarCuentaRequest;
import com.sofka.backend.account.domain.dto.CuentaRequest;
import com.sofka.backend.account.domain.dto.MessageData;
import com.sofka.backend.account.domain.exception.CuentaNotFoundException;
import com.sofka.backend.account.domain.model.Cuenta;
import com.sofka.backend.account.domain.service.ICuentaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Date;

@RestController
@RequestMapping("/api/cuentas")
@Tag(name = "Cuentas", description = "API para gestión de cuentas")
public class CuentaController {

    @Autowired
    private ICuentaService  cuentaService;

    @PostMapping
    public ResponseEntity<MessageData> crear(@RequestBody CuentaRequest request) {
        MessageData response = cuentaService.crear(request);
        HttpStatus status = response.getSuccess() ? HttpStatus.CREATED : HttpStatus.BAD_REQUEST;
        return ResponseEntity.status(status).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cuenta> obtenerPorId(@PathVariable Long id) {
        try {
            Cuenta cuenta = cuentaService.obtenerPorId(id);
            return ResponseEntity.ok(cuenta);
        } catch (CuentaNotFoundException e) {
            return ResponseEntity.notFound().build();
        }catch (Exception e){
            return ResponseEntity.internalServerError().build();

        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<MessageData> actualizar(
            @PathVariable Long id,
            @RequestBody ActualizarCuentaRequest request) {
        MessageData response = cuentaService.actualizar(id, request);
        HttpStatus status = response.getSuccess() ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        return ResponseEntity.status(status).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MessageData> eliminar(@PathVariable Long id) {
        MessageData response = cuentaService.eliminar(id);
        HttpStatus status = response.getSuccess() ? HttpStatus.OK : HttpStatus.NOT_FOUND;
        return ResponseEntity.status(status).body(response);
    }

    @PatchMapping("/{id}/saldo")
    public ResponseEntity<MessageData> actualizarSaldo(
            @PathVariable Long id,
            @RequestParam BigDecimal nuevoSaldo) {
        MessageData response = cuentaService.actualizarSaldo(id, nuevoSaldo);
        HttpStatus status = response.getSuccess() ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        return ResponseEntity.status(status).body(response);
    }





}
