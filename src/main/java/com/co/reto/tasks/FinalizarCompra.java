package com.co.reto.tasks;

import com.co.reto.userinterfaces.PaginaCarrito;
import com.co.reto.userinterfaces.PaginaCheckout;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.Tasks;

public class FinalizarCompra implements Task {

    private final String nombre;
    private final String apellido;
    private final String codigoPostal;

    public FinalizarCompra(String nombre, String apellido, String codigoPostal) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.codigoPostal = codigoPostal;
    }

    public static FinalizarCompra conDatos(String nombre, String apellido, String codigoPostal) {
        return Tasks.instrumented(FinalizarCompra.class, nombre, apellido, codigoPostal);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaCarrito.BTN_PAGAR),
                Enter.theValue(nombre).into(PaginaCheckout.TXT_NOMBRE),
                Enter.theValue(apellido).into(PaginaCheckout.TXT_APELLIDO),
                Enter.theValue(codigoPostal).into(PaginaCheckout.TXT_CODIGO_POSTAL),
                Click.on(PaginaCheckout.BTN_CONTINUAR),
                Click.on(PaginaCheckout.BTN_FINALIZAR)
        );
    }
}
