package co.sqasa.reto.pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import java.time.Duration;

@DefaultUrl("https://demoblaze.com")
public class DemoBlazeHomePage extends PageObject {

    @FindBy(id = "login2")
    private WebElementFacade btnAbrirLogin;

    @FindBy(id = "loginusername")
    private WebElementFacade txtUsuario;

    @FindBy(id = "loginpassword")
    private WebElementFacade txtClave;

    @FindBy(xpath = "//button[text()='Log in']")
    private WebElementFacade btnConfirmarLogin;

    @FindBy(id = "nameofuser")
    private WebElementFacade lblBienvenidaUsuario;

    public void abrirModalLogin() {
        btnAbrirLogin.waitUntilClickable().click();
    }

    public void ingresarCredenciales(String correo, String clave) {
        txtUsuario.waitUntilVisible().type(correo);
        txtClave.waitUntilVisible().type(clave);
    }

    public void confirmarLogin() {
        btnConfirmarLogin.waitUntilClickable().click();
    }

    public String obtenerTextoBienvenida() {
        lblBienvenidaUsuario.withTimeoutOf(Duration.ofSeconds(10)).waitUntilVisible();
        return lblBienvenidaUsuario.getText();
    }
}
