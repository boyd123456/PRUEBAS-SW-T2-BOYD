package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.questions.Text;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class VerificarResumen implements Task {

    private final String expectedTotal;

    public VerificarResumen(String expectedTotal) {
        this.expectedTotal = expectedTotal;
    }

    public static VerificarResumen conTotal(String expectedTotal) {
        return new VerificarResumen(expectedTotal);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.should(
                seeThat(
                        Text.of(
                                Target.the("Item total")
                                        .locatedBy(CheckoutPage.ITEM_TOTAL)
                        ),
                        containsString(expectedTotal)
                )
        );
    }
}