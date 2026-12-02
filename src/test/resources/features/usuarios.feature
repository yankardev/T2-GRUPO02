@api
Feature: Consulta de usuarios mediante API REST

  Scenario: Obtener correctamente la lista de usuarios
    Given que el servicio JSONPlaceholder esta configurado
    When realizo una peticion GET al recurso "/users"
    Then el codigo de respuesta debe ser 200
    And la lista de usuarios no debe estar vacia