package edu.pe.cibertec.saucedemo.stepdefinitions;

import edu.pe.cibertec.saucedemo.questions.TheErrorMessage;
import edu.pe.cibertec.saucedemo.questions.ThePageTitle;
import edu.pe.cibertec.saucedemo.tasks.LoginAs;
import edu.pe.cibertec.saucedemo.tasks.OpenTheLoginPage;
import edu.pe.cibertec.saucedemo.tasks.VerificarSesion;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.abilities.BrowseTheWebWithPlaywright;
import net.serenitybdd.screenplay.playwright.interactions.Click;
import net.serenitybdd.screenplay.playwright.questions.Visibility;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

public class LoginStepDefinitions {

    private static long pageLoadTime;

    @Given("{word} is on the SauceDemo login page")
    public void openLoginPage(String actorName) {

        Actor actor = OnStage.theActorCalled(actorName);

        actor.whoCan(
                BrowseTheWebWithPlaywright.usingTheDefaultConfiguration()
        );

        actor.attemptsTo(
                OpenTheLoginPage.page()
        );
    }

    @When("she logs in with username {string} and password {string}")
    public void loginWith(String username, String password) {

        long startTime = System.currentTimeMillis();

        OnStage.theActorInTheSpotlight().attemptsTo(
                LoginAs.user(username).withPassword(password)
        );

        pageLoadTime = System.currentTimeMillis() - startTime;

        System.out.println(
                "Tiempo de carga del login: "
                        + pageLoadTime
                        + " milisegundos"
        );
    }

    @Then("she should be redirect to the inventory page")
    public void shouldBeRedirectedToInventoryPage() {

        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        ThePageTitle.displayed(),
                        equalTo("Products")
                )
        );
    }

    @Then("she should see the page title {string}")
    public void shouldSeeThePageTitle(String pageTitle) {

        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        ThePageTitle.displayed(),
                        equalTo(pageTitle)
                )
        );
    }

    @Then("she should see the error message {string}")
    public void shouldSeeTheErrorMessage(String errorMessage) {

        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        TheErrorMessage.displayed(),
                        equalTo(errorMessage)
                )
        );
    }

    @Then("she should remain on the login page")
    public void shouldRemainOnTheLoginPage() {

        Target loginButton =
                Target.the("Login button")
                        .locatedBy("[data-test='login-button']");

        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        Visibility.of(loginButton),
                        is(true)
                )
        );
    }

    @And("the page load time should be greater than {long} milliseconds")
    public void pageLoadTimeShouldBeGreaterThan(long milliseconds) {

        assertThat(pageLoadTime)
                .as(
                        "El tiempo de carga debe ser mayor que %s milisegundos",
                        milliseconds
                )
                .isGreaterThan(milliseconds);
    }

    @And("she navigates to the cart page")
    public void sheNavigatesToTheCartPage() {

        Target cartLink =
                Target.the("Shopping cart")
                        .locatedBy("[data-test='shopping-cart-link']");

        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(cartLink)
        );
    }

    @And("she navigates back to the inventory page")
    public void sheNavigatesBackToTheInventoryPage() {

        OnStage.theActorInTheSpotlight().attemptsTo(
                VerificarSesion.despuesDeNavegar()
        );
    }

    @Then("she should still be logged in")
    public void sheShouldStillBeLoggedIn() {

        Target productsTitle =
                Target.the("Products title")
                        .locatedBy("[data-test='title']");

        Boolean titleIsVisible =
                Visibility.of(productsTitle)
                        .answeredBy(
                                OnStage.theActorInTheSpotlight()
                        );

        assertThat(titleIsVisible)
                .as("La sesión debe continuar activa")
                .isTrue();
    }

    @And("she should see the page title Products")
    public void sheShouldSeeTheProductsPageTitle() {

        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        ThePageTitle.displayed(),
                        equalTo("Products")
                )
        );
    }
}