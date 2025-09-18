package com.co.reto.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaInicioSesion {
    public static final Target TXT_USUARIO     = Target.the("campo usuario").located(By.id("user-name"));
    public static final Target TXT_CONTRASENA  = Target.the("campo contraseña").located(By.id("password"));
    public static final Target BTN_INGRESAR    = Target.the("botón ingresar").located(By.id("login-button"));
}
