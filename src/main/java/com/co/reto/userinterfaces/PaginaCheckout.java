package com.co.reto.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaCheckout {
    public static final Target TXT_NOMBRE        = Target.the("campo nombre").located(By.id("first-name"));
    public static final Target TXT_APELLIDO      = Target.the("campo apellido").located(By.id("last-name"));
    public static final Target TXT_CODIGO_POSTAL = Target.the("campo código postal").located(By.id("postal-code"));
    public static final Target BTN_CONTINUAR     = Target.the("botón continuar").located(By.id("continue"));
    public static final Target BTN_FINALIZAR     = Target.the("botón finalizar compra").located(By.id("finish"));
}
