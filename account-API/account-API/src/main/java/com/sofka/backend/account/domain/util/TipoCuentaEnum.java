package com.sofka.backend.account.domain.util;

import lombok.Getter;

@Getter
public enum TipoCuentaEnum {
    AHORRO("01", "Cuenta de Ahorro","AHORRO"),
    CORRIENTE("02", "Cuenta Corriente","CORRIENTE");

    private final String codigo;
    private final String descripcion;
    private final String nombre;


    TipoCuentaEnum(String codigo, String descripcion,String nombre ) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.nombre = nombre;
    }


    public static TipoCuentaEnum fromCodigo(String codigo) {
        for (TipoCuentaEnum tipo : values()) {
            if (tipo.codigo.equalsIgnoreCase(codigo)) {
                return tipo;
            }
        }
        return null;
    }


    public static TipoCuentaEnum fromNombre(String nombre) {
        try {
            return valueOf(nombre.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public static TipoCuentaEnum fromName(String nombre) {
        for (TipoCuentaEnum tipo : values()) {
            if (tipo.nombre.equalsIgnoreCase(nombre)) {
                return tipo;
            }
        }
        return null;
    }


}
