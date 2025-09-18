package com.co.reto.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaCarrito {
    public static final Target BTN_PAGAR = Target.the("botón para ir a checkout").located(By.id("checkout"));
}
