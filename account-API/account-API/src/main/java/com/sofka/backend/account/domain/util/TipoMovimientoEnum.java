package com.sofka.backend.account.domain.util;

import lombok.Getter;

@Getter
public enum TipoMovimientoEnum {

    INGRESO("I","Ingreso a la cuenta", "INGRESO"),
    EGRESO("E","Egreso a la cuenta", "EGRESO");

    private final String codigo;
    private final String descripcion;
    private final String nombre;

    TipoMovimientoEnum(String codigo, String descripcion, String nombre) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.nombre = nombre;
    }


    public static TipoMovimientoEnum fromCodigo(String codigo) {
        for (TipoMovimientoEnum tipo : values()) {
            if (tipo.codigo.equalsIgnoreCase(codigo)) {
                return tipo;
            }
        }
        return null;
    }


    public static TipoMovimientoEnum fromNombre(String nombre) {
        try {
            return valueOf(nombre.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public static TipoMovimientoEnum fromName(String nombre) {
        for (TipoMovimientoEnum tipo : values()) {
            if (tipo.nombre.equalsIgnoreCase(nombre)) {
                return tipo;
            }
        }
        return null;
    }

}
