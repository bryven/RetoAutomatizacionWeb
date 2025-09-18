package com.co.reto.tasks;

import com.co.reto.enums.DatosCompra;
import com.co.reto.userinterfaces.PaginaCarrito;
import com.co.reto.userinterfaces.PaginaCheckout;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.Tasks;

public class FinalizarCompra implements Task {

    public FinalizarCompra() {
    }

    public static FinalizarCompra conDatos() {
        return Tasks.instrumented(FinalizarCompra.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaCarrito.BTN_PAGAR),
                Enter.theValue(DatosCompra.NOMBRE.getValor()).into(PaginaCheckout.TXT_NOMBRE),
                Enter.theValue(DatosCompra.APELLIDO.getValor()).into(PaginaCheckout.TXT_APELLIDO),
                Enter.theValue(DatosCompra.CODIGO_POSTAL.getValor()).into(PaginaCheckout.TXT_CODIGO_POSTAL),
                Click.on(PaginaCheckout.BTN_CONTINUAR),
                Click.on(PaginaCheckout.BTN_FINALIZAR)
        );
    }
}
