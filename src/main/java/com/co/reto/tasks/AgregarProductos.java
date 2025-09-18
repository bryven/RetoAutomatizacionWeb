package com.co.reto.tasks;

import com.co.reto.userinterfaces.PaginaProductos;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.Tasks;

public class AgregarProductos implements Task {

    public static AgregarProductos alCarrito() {
        return Tasks.instrumented(AgregarProductos.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaProductos.BTN_AGREGAR_MORRAL),
                Click.on(PaginaProductos.BTN_AGREGAR_CAMISETA),
                Click.on(PaginaProductos.ICON_CARRITO)
        );
    }
}