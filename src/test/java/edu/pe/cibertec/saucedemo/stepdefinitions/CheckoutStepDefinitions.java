package edu.pe.cibertec.saucedemo.stepdefinitions;

import edu.pe.cibertec.saucedemo.tasks.AgregarAlCarrito;
import edu.pe.cibertec.saucedemo.tasks.CompletarCheckout;
import edu.pe.cibertec.saucedemo.tasks.VerificarResumen;
import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.Click;
import net.serenitybdd.screenplay.playwright.questions.Text;
import net.serenitybdd.screenplay.playwright.questions.Visibility;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

public class CheckoutStepDefinitions {

    @And("she adds the product {string} to the cart for checkout")
    public void sheAddsTheProductToTheCartForCheckout(String productName) {

        OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarAlCarrito.product(productName)
        );
    }

    @And("she proceeds to checkout with first name {string}, last name {string} and postal code {string}")
    public void sheProceedsToCheckout(
            String firstName,
            String lastName,
            String postalCode
    ) {

        OnStage.theActorInTheSpotlight().attemptsTo(
                CompletarCheckout.conDatos(
                        firstName,
                        lastName,
                        postalCode
                )
        );
    }

    @And("she verifies the order summary shows item total {string}")
    public void sheVerifiesTheOrderSummary(String expectedTotal) {

        OnStage.theActorInTheSpotlight().attemptsTo(
                VerificarResumen.conTotal(expectedTotal)
        );
    }

    @And("she completes the order")
    public void sheCompletesTheOrder() {

        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(
                        Target.the("Finish button")
                                .locatedBy(CheckoutPage.FINISH_BUTTON)
                )
        );
    }

    @Then("she should see the confirmation message {string}")
    public void sheShouldSeeTheConfirmationMessage(String expectedMessage) {

        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        Text.of(
                                Target.the("Confirmation message")
                                        .locatedBy(
                                                CheckoutPage.CONFIRMATION_MESSAGE
                                        )
                        ),
                        equalTo(expectedMessage)
                )
        );
    }

    @Then("she should see the checkout error message {string}")
    public void sheShouldSeeTheCheckoutErrorMessage(String expectedMessage) {

        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        Text.of(
                                Target.the("Checkout error message")
                                        .locatedBy(CheckoutPage.ERROR_MESSAGE)
                        ),
                        equalTo(expectedMessage)
                )
        );
    }

    @And("the checkout form should remain visible")
    public void theCheckoutFormShouldRemainVisible() {

        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        Visibility.of(
                                Target.the("Checkout form")
                                        .locatedBy(
                                                CheckoutPage.FIRST_NAME_FIELD
                                        )
                        ),
                        is(true)
                )
        );
    }
}