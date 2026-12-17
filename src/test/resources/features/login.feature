@login
Feature: Inicio de sesión

  Scenario: Ingreso exitoso
    Given que Ana abre CiberEnvíos
    When inicia sesión con usuario "ana" y contraseña "Cibertec123"
    Then debería ver el saludo "Hola, Ana Flores"

  Scenario Outline: Validaciones del inicio de sesión
    Given que Ana abre CiberEnvíos
    When inicia sesión con usuario "<usuario>" y contraseña "<contrasena>"
    Then debería ver el mensaje "<mensaje>"
    And la app debería seguir en el login

    Examples:
      | usuario | contrasena | mensaje                    |
      |         | Cibertec123 | El usuario es obligatorio  |
      | ana     |             | La contraseña es obligatoria |
      | ana     | incorrecta  | Credenciales inválidas    |
