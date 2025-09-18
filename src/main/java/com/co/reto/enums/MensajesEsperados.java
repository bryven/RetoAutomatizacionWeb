package com.co.reto.enums;

public enum MensajesEsperados {
    ORDEN_EXITOSA("THANK YOU FOR YOUR ORDER");

    private final String valor;

    MensajesEsperados(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
