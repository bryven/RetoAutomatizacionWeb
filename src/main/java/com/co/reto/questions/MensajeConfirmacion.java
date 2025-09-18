package com.co.reto.questions;

import com.co.reto.userinterfaces.PaginaFinalizacion;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class MensajeConfirmacion implements Question<String> {

    public static Question<String> es() {
        return new MensajeConfirmacion();
    }

    @Override
    public String answeredBy(Actor actor) {
        return PaginaFinalizacion.LBL_MENSAJE_CONFIRMACION.resolveFor(actor).getText();
    }
}
