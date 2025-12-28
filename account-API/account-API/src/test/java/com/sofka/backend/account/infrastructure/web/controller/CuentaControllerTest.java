package com.sofka.backend.account.infrastructure.web.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sofka.backend.account.domain.dto.ActualizarCuentaRequest;
import com.sofka.backend.account.domain.dto.CuentaRequest;
import com.sofka.backend.account.domain.dto.MessageData;
import com.sofka.backend.account.domain.exception.CuentaNotFoundException;
import com.sofka.backend.account.domain.model.Cuenta;
import com.sofka.backend.account.domain.service.ICuentaService;
import com.sofka.backend.account.infrastructure.config.AccountApiApplication;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@SpringBootTest(classes = AccountApiApplication.class)
@AutoConfigureMockMvc
public class CuentaControllerTest {


    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ICuentaService cuentaService;



    @Test
    @DisplayName("GET /api/cuentas/{id} - Debe retornar 200 OK cuando la cuenta existe")
    public void WHEN_se_busca_cuenta_existente_THEN_retorna_200_OK() throws Exception {
        Long cuentaId = 1L;
        Cuenta cuenta = new Cuenta();
        cuenta.setId(cuentaId);
        cuenta.setNumeroCuenta("1609908997779999");
        cuenta.setSaldoInicial(BigDecimal.valueOf(1000.00));
        cuenta.setTipoCuenta("AHORROS");

        when(cuentaService.obtenerPorId(cuentaId)).thenReturn(cuenta);

        mockMvc.perform(get("/api/cuentas/{id}", cuentaId)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(cuentaId))
                .andExpect(jsonPath("$.numeroCuenta").value("1609908997779999"))
                .andExpect(jsonPath("$.saldoInicial").value(1000.00))
                .andExpect(jsonPath("$.tipoCuenta").value("AHORROS"));
    }

    @Test
    @DisplayName("GET /api/cuentas/{id} - Debe retornar 404 NOT FOUND cuando la cuenta no existe")
    public void WHEN_se_busca_cuenta_inexistente_THEN_retorna_404_NOT_FOUND() throws Exception {
        Long cuentaId = 999L;
        when(cuentaService.obtenerPorId(cuentaId)).thenThrow(new CuentaNotFoundException("Cuenta no encontrada"));

        mockMvc.perform(get("/api/cuentas/{id}", cuentaId)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("GET /api/cuentas/{id} - Debe retornar 500 INTERNAL SERVER ERROR cuando ocurre error inesperado")
    public void WHEN_ocurre_error_inesperado_al_buscar_cuenta_THEN_retorna_500() throws Exception {

        Long cuentaId = 1L;
        when(cuentaService.obtenerPorId(cuentaId)).thenThrow(new RuntimeException("Error interno"));

        mockMvc.perform(get("/api/cuentas/{id}", cuentaId)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isInternalServerError());
    }


    @Test
    @DisplayName("POST /api/cuentas - Debe retornar 201 CREATED cuando se crea cuenta exitosamente")
    public void WHEN_se_crea_cuenta_valida_THEN_retorna_201_CREATED() throws Exception {
        CuentaRequest request = new CuentaRequest();
        request.setSaldoInicial(BigDecimal.valueOf(500.00));
        request.setTipoCuenta("CORRIENTE");
        request.setClienteId(1L);

        MessageData response = new MessageData(true, "Cuenta creada exitosamente");

        when(cuentaService.crear(any(CuentaRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/cuentas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Cuenta creada exitosamente"));
    }


    @Test
    @DisplayName("PATCH /api/cuentas/{id}/saldo - Debe retornar 200 OK cuando se actualiza saldo exitosamente")
    public void WHEN_se_actualiza_saldo_exitosamente_THEN_retorna_200_OK() throws Exception {
        Long cuentaId = 1L;
        BigDecimal nuevoSaldo = BigDecimal.valueOf(2000.00);
        MessageData response = new MessageData(true, "Saldo actualizado exitosamente");

        when(cuentaService.actualizarSaldo(cuentaId, nuevoSaldo)).thenReturn(response);

        mockMvc.perform(patch("/api/cuentas/{id}/saldo", cuentaId)
                        .param("nuevoSaldo", nuevoSaldo.toString())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Saldo actualizado exitosamente"));
    }

    @Test
    @DisplayName("PATCH /api/cuentas/{id}/saldo - Debe retornar 400 BAD REQUEST cuando el saldo es inválido")
    public void WHEN_se_actualiza_saldo_invalido_THEN_retorna_400_BAD_REQUEST() throws Exception {
        Long cuentaId = 1L;
        BigDecimal nuevoSaldo = BigDecimal.valueOf(-500.00);
        MessageData response = new MessageData(false, "El saldo no puede ser negativo");

        when(cuentaService.actualizarSaldo(cuentaId, nuevoSaldo)).thenReturn(response);

        mockMvc.perform(patch("/api/cuentas/{id}/saldo", cuentaId)
                        .param("nuevoSaldo", nuevoSaldo.toString())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value("El saldo no puede ser negativo"));
    }

}
