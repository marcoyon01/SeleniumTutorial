package framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    private WebDriver driver;

    @FindBy(id = "username")
    private WebElement txtUsername;

    @FindBy(id = "password")
    private WebElement txtPassword;

    @FindBy(css = "button[type='submit']")
    private WebElement btnLogin;

    @FindBy(id = "flash")
    private WebElement lblMensaje;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void abrirPagina(String url) {
        driver.get(url);
    }

    public void ingresarUsuario(String usuario) {
        txtUsername.sendKeys(usuario);
    }

    public void ingresarPassword(String password) {
        txtPassword.sendKeys(password);
    }

    public void clickLogin() {
        btnLogin.click();
    }

    public String obtenerMensaje() {
        return lblMensaje.getText();
    }
}
