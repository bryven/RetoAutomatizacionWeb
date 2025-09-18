package com.co.reto.tasks;

import com.co.reto.enums.Credenciales;
import com.co.reto.userinterfaces.PaginaInicioSesion;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.Tasks;

public class IniciarSesion implements Task {

    public IniciarSesion() {
    }

    public static IniciarSesion conCredenciales() {
        return Tasks.instrumented(IniciarSesion.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(Credenciales.USUARIO.getValor()).into(PaginaInicioSesion.TXT_USUARIO),
                Enter.theValue(Credenciales.CONTRASENA.getValor()).into(PaginaInicioSesion.TXT_CONTRASENA),
                Click.on(PaginaInicioSesion.BTN_INGRESAR)
        );
    }
}