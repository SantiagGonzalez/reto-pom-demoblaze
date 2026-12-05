Feature: Inicio de sesion en DemoBlaze usando patron POM

  Scenario: Inicio de sesion exitoso con usuario registrado
    Given que el usuario abre la pagina principal de DemoBlaze
    When inicia sesion con el correo "santiago.sqa@test.com" y clave "Clave1234*"
    Then deberia visualizar el mensaje de bienvenida "Welcome santiago.sqa@test.com"
