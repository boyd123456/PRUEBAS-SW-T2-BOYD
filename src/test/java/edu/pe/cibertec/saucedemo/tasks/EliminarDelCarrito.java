package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.Click;

public class EliminarDelCarrito {

    public static Performable product(String productName) {

        return Task.where(
                "{0} removes the product '" + productName + "' from the cart",

                Click.on(
                        Target.the("Shopping cart")
                                .locatedBy(CarritoPage.CART_LINK)
                ),

                Click.on(
                        Target.the("Remove " + productName + " button")
                                .locatedBy(
                                        CarritoPage.removeProductButton(productName)
                                )
                )
        );
    }

    private EliminarDelCarrito() {
    }
}