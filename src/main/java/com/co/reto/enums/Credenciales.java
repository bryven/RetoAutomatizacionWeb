package com.co.reto.enums;

public enum Credenciales {
    USUARIO("standard_user"),
    CONTRASENA("secret_sauce");

    private final String valor;

    Credenciales(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
