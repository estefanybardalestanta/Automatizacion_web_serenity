package com.nttdata.stepDefinitions;

import com.nttdata.pages.CatalogoPage;
import com.nttdata.pages.HomePage;
import com.nttdata.questions.AlertaQuestion;
import com.nttdata.questions.LoginQuestion;
import com.nttdata.tasks.Compra;
import com.nttdata.tasks.IniciarSesion;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.equalTo;

public class iniciarSesionStepDefinition {
    @And("selecciona el item Log in para el regisrto de usuario")
    public void bseleccionaElItemLogInParaElRegisrtoDeUsuario() {
        theActorInTheSpotlight().attemptsTo(Click.on(HomePage.ITM_LOG_IN));
    }

    @When("se logea ingresando nombre de usuario {string}  y contrasenia {string}")
    public void bseLogeaIngresandoNombreDeUsuarioYContrasenia(String username, String contrasenia) {
        theActorInTheSpotlight().attemptsTo(IniciarSesion.withData(username, contrasenia));
    }

    @Then("se inicia sesion de manera exitosa")
    public void seIniciaSesionDeManeraExitosa() {

        theActorInTheSpotlight().attemptsTo(WaitUntil.the(HomePage.ITM_LOG_OUT, isVisible()).forNoMoreThan(30).seconds());
        theActorInTheSpotlight().should(seeThat(LoginQuestion.visibleEn(HomePage.ITM_LOG_OUT), equalTo("Log out")));
    }

    @Then("se muestra el mensaje de que el usuario no existe")
    public void seMuestraElMensajeDeQueElUsuarioNoExiste() {
        theActorInTheSpotlight().should(
                seeThat(AlertaQuestion.texto(), equalTo("User does not exist."))
        );
    }

    @And("selecciona id de producto")
    public void seleccionaIdDeProducto() {
        theActorInTheSpotlight().attemptsTo(Click.on(CatalogoPage.BTN_ID));
    }

    @And("selecciona Add To Card")
    public void seleccionaAddToCard() {
        theActorInTheSpotlight().attemptsTo(Click.on(CatalogoPage.BTN_ADD));
    }

    @And("se muestra el mensaje product added")
    public void seMuestraElMensajeProductAdded() {
        theActorInTheSpotlight().should(
                seeThat(AlertaQuestion.texto(), equalTo(b
        );

    }

    @And("selecciona Cart")
    public void seleccionaCart() {
        theActorInTheSpotlight().attemptsTo(Click.on(CatalogoPage.BTN_CART));
    }

    @And("selecciona Place Order")
    public void seleccionaPlaceOrder() {
        theActorInTheSpotlight().attemptsTo(Click.on(CatalogoPage.BTN_PLACE_ORDER));
    }

    @And("se registra la compra con {string}, {string}, {string}, {string}, {string}, {string}")
    public void seRegistraLaCompraCon(String name, String country, String city, String card, String month, String year) {
        theActorInTheSpotlight().attemptsTo(Compra.withData(name, country, city, card, month, year));
    }

    @And("validar mensaje OK")
    public void validarMensajeOk() throws InterruptedException {
        String texto = Text.of(CatalogoPage.ID_BUTTON).answeredBy(theActorInTheSpotlight());
        if (texto.equals("OK"))
        {
            theActorInTheSpotlight().attemptsTo(Click.on(CatalogoPage.ID_BUTTON));
            Thread.sleep(10000);
        }
    }
}
