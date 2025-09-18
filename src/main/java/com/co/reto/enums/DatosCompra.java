package com.co.reto.enums;

public enum DatosCompra {
    NOMBRE("Juan"),
    APELLIDO("Pérez"),
    CODIGO_POSTAL("110011");

    private final String valor;

    DatosCompra(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
