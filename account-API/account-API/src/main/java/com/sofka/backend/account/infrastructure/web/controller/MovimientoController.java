package com.sofka.backend.account.infrastructure.web.controller;

import com.sofka.backend.account.application.service.MovimientoService;
import com.sofka.backend.account.domain.dto.MessageData;
import com.sofka.backend.account.domain.dto.MovimientoRequest;
import com.sofka.backend.account.domain.exception.CuentaNotFoundException;
import com.sofka.backend.account.domain.model.Cuenta;
import com.sofka.backend.account.domain.model.Movimiento;
import com.sofka.backend.account.domain.service.IMovimientoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController
@RequestMapping("/api/movimientos")
@RequiredArgsConstructor
@Tag(name = "Movimientos", description = "API para gestión de movimientos")
public class MovimientoController {

    @Autowired
    private final IMovimientoService movimientoService;

    @PostMapping
    public ResponseEntity<MessageData> crear(@RequestBody MovimientoRequest request) {
        MessageData response = movimientoService.crear(request);
        HttpStatus status = response.getSuccess() ? HttpStatus.CREATED : HttpStatus.BAD_REQUEST;
        return ResponseEntity.status(status).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Movimiento> obtenerPorId(@PathVariable Long id) {
        try {
            Movimiento movimiento = movimientoService.obtenerPorId(id);
            return ResponseEntity.ok(movimiento);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<MessageData> actualizar(
            @PathVariable Long id,
            @RequestBody MovimientoRequest request) {
        MessageData response = movimientoService.actualizar(id, request);
        HttpStatus status = response.getSuccess() ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
        return ResponseEntity.status(status).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MessageData> eliminar(@PathVariable Long id) {
        MessageData response = movimientoService.eliminar(id);
        HttpStatus status = response.getSuccess() ? HttpStatus.OK : HttpStatus.NOT_FOUND;
        return ResponseEntity.status(status).body(response);
    }



}
