Feature: Login en la aplicación

  Scenario: Login exitoso
    Given que estoy en la pagina de login
    When ingreso el usuario "tomsmith" y la contraseña "SuperSecretPassword!"
    Then debería ver el mensaje "You logged into a secure area!"

