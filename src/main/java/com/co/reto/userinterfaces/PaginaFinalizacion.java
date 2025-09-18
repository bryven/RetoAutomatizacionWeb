package com.co.reto.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaFinalizacion {
    public static final Target LBL_MENSAJE_CONFIRMACION = Target.the("etiqueta de mensaje de confirmación")
            .located(By.cssSelector(".complete-header"));
}