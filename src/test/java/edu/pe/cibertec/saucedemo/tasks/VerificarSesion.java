package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.InventoryPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.Click;
import net.serenitybdd.screenplay.playwright.questions.Text;
import net.serenitybdd.screenplay.playwright.questions.Visibility;

import static org.assertj.core.api.Assertions.assertThat;

public class VerificarSesion implements Task {

    private static final Target CONTINUE_SHOPPING_BUTTON =
            Target.the("Continue shopping button")
                    .locatedBy("[data-test='continue-shopping']");

    private static final Target PRODUCTS_TITLE =
            Target.the("Products page title")
                    .locatedBy(InventoryPage.PAGE_TITLE);

    public static VerificarSesion despuesDeNavegar() {
        return new VerificarSesion();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(CONTINUE_SHOPPING_BUTTON)
        );

        Boolean titleIsVisible =
                Visibility.of(PRODUCTS_TITLE).answeredBy(actor);

        String titleText =
                Text.of(PRODUCTS_TITLE).answeredBy(actor);

        assertThat(titleIsVisible)
                .as("El título Products debe estar visible")
                .isTrue();

        assertThat(titleText)
                .as("La sesión debe continuar activa")
                .contains("Products");
    }
}