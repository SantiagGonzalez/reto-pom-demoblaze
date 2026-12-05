package co.sqasa.reto.steps;

import co.sqasa.reto.pages.DemoBlazeHomePage;
import net.serenitybdd.annotations.Step;
import org.junit.Assert;

public class LoginSteps {

    DemoBlazeHomePage homePage;

    @Step("Abrir la pagina principal de DemoBlaze")
    public void abrirPaginaDemoBlaze() {
        homePage.open();
    }

    @Step("Iniciar sesion con usuario {0}")
    public void iniciarSesion(String correo, String clave) {
        homePage.abrirModalLogin();
        homePage.ingresarCredenciales(correo, clave);
        homePage.confirmarLogin();
    }

    @Step("Validar que se muestre el mensaje {0}")
    public void validarBienvenida(String mensajeEsperado) {
        Assert.assertEquals(mensajeEsperado, homePage.obtenerTextoBienvenida());
    }
}
