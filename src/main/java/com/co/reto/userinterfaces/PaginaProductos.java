package com.co.reto.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaProductos {
    public static final Target BTN_AGREGAR_MORRAL   = Target.the("botón agregar Sauce Labs Backpack")
            .located(By.id("add-to-cart-sauce-labs-backpack"));
    public static final Target BTN_AGREGAR_CAMISETA = Target.the("botón agregar Sauce Labs Bolt T-Shirt")
            .located(By.id("add-to-cart-sauce-labs-bolt-t-shirt"));
    public static final Target ICON_CARRITO         = Target.the("ícono del carrito de compras")
            .located(By.id("shopping_cart_container"));
}
