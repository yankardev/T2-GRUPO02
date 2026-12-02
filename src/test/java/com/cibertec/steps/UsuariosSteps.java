package com.cibertec.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class UsuariosSteps {

    private String baseUrl;
    private Response respuesta;

    @Given("que el servicio JSONPlaceholder esta configurado")
    public void configurarServicio() {

        baseUrl = "https://jsonplaceholder.typicode.com";

        System.out.println("Servicio configurado: " + baseUrl);
    }

    @When("realizo una peticion GET al recurso {string}")
    public void realizarPeticionGet(String recurso) {

        respuesta = SerenityRest.given()
                .baseUri(baseUrl)
                .accept("application/json")
                .when()
                .get(recurso);

        System.out.println("Peticion GET: " + recurso);
        System.out.println("Codigo HTTP: " + respuesta.getStatusCode());
    }

    @Then("el codigo de respuesta debe ser {int}")
    public void validarCodigoRespuesta(int codigoEsperado) {

        assertEquals(
                codigoEsperado,
                respuesta.getStatusCode(),
                "El codigo HTTP no es el esperado"
        );

        System.out.println("Codigo HTTP validado correctamente");
    }

    @And("la lista de usuarios no debe estar vacia")
    public void validarRespuesta() {

        assertFalse(
                respuesta.jsonPath().getList("$").isEmpty(),
                "La lista de usuarios esta vacia"
        );

        System.out.println("Respuesta JSON:");
        respuesta.prettyPrint();

        System.out.println("RESULTADO: PRUEBA API EXITOSA");
    }
}