package framework.runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "framework", //Le dice a Cucumber dónde buscar las step definitions (clases Java con @Given, @When, @Then).
        plugin = {"pretty", "html:target/cucumber-report.html"}, // pretty → imprime los pasos en la consola de forma legible (color, formato indentado). | html:target/cucumber-report.html → genera un reporte HTML en la carpeta target después de ejecutar los tests.
        monochrome = false //Hace que la salida en consola se vea sin caracteres raros ni colores (solo texto plano).
)
public class TestRunner {
}
