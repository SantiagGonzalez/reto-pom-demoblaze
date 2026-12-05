package co.sqasa.reto.stepdefinitions;

import co.sqasa.reto.steps.LoginSteps;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

public class LoginStepDefinitions {

    @Steps
    LoginSteps loginSteps;

    @Given("que el usuario abre la pagina principal de DemoBlaze")
    public void abrirDemoBlaze() {
        loginSteps.abrirPaginaDemoBlaze();
    }

    @When("inicia sesion con el correo {string} y clave {string}")
    public void iniciarSesion(String correo, String clave) {
        loginSteps.iniciarSesion(correo, clave);
    }

    @Then("deberia visualizar el mensaje de bienvenida {string}")
    public void validarMensajeBienvenida(String mensajeEsperado) {
        loginSteps.validarBienvenida(mensajeEsperado);
    }
}
