package edu.pe.cibertec.saucedemo.stepdefinitions;

import edu.pe.cibertec.saucedemo.tasks.AgregarAlCarrito;
import edu.pe.cibertec.saucedemo.tasks.EliminarDelCarrito;
import edu.pe.cibertec.saucedemo.ui.CarritoPage;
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

public class CarritoStepDefinitions {

    @And("she adds the product {string} to the cart")
    public void sheAddsTheProductToTheCart(String productName) {

        OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarAlCarrito.product(productName)
        );
    }

    @And("she removes the product {string} from the cart")
    public void sheRemovesTheProductFromTheCart(String productName) {

        OnStage.theActorInTheSpotlight().attemptsTo(
                EliminarDelCarrito.product(productName)
        );
    }

    @Then("the cart icon should display {string}")
    public void theCartIconShouldDisplay(String expectedCounter) {

        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        Text.of(
                                Target.the("Cart counter")
                                        .locatedBy(CarritoPage.CART_COUNTER)
                        ),
                        equalTo(expectedCounter)
                )
        );
    }

    @And("the cart should contain {string} and {string}")
    public void theCartShouldContainTwoProducts(
            String firstProduct,
            String secondProduct
    ) {

        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(
                        Target.the("Shopping cart")
                                .locatedBy(CarritoPage.CART_LINK)
                )
        );

        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        Visibility.of(
                                Target.the(firstProduct)
                                        .locatedBy(
                                                CarritoPage.productName(firstProduct)
                                        )
                        ),
                        is(true)
                ),

                seeThat(
                        Visibility.of(
                                Target.the(secondProduct)
                                        .locatedBy(
                                                CarritoPage.productName(secondProduct)
                                        )
                        ),
                        is(true)
                )
        );
    }

    @And("the cart should only contain {string}")
    public void theCartShouldOnlyContain(String productName) {

        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        Visibility.of(
                                Target.the(productName)
                                        .locatedBy(
                                                CarritoPage.productName(productName)
                                        )
                        ),
                        is(true)
                )
        );
    }
}