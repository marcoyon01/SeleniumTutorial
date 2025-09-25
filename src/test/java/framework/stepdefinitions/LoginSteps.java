package framework.stepdefinitions;

import framework.hooks.Hooks;
import framework.pages.LoginPage;
import io.cucumber.java.en.*;
import static org.junit.Assert.assertTrue;

public class LoginSteps {

    private LoginPage loginPage;

    @Given("que estoy en la pagina de login")
    public void que_estoy_en_la_pagina_de_login() {
        loginPage = new LoginPage(Hooks.driver);
        loginPage.abrirPagina("https://the-internet.herokuapp.com/login");
    }

    @When("ingreso el usuario {string} y la contraseña {string}")
    public void ingreso_el_usuario_y_la_contraseña(String usuario, String password) {
        loginPage.ingresarUsuario(usuario);
        loginPage.ingresarPassword(password);
        loginPage.clickLogin();
    }

    @Then("debería ver el mensaje {string}")
    public void deberia_ver_el_mensaje(String mensajeEsperado) {
        String mensaje = loginPage.obtenerMensaje();
        assertTrue("El mensaje no coincide", mensaje.contains(mensajeEsperado));
    }
}
