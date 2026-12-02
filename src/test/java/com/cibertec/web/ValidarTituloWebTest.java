package com.cibertec.web;

import net.serenitybdd.junit5.SerenityJUnit5Extension;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(SerenityJUnit5Extension.class)
@DisplayName("Automatizacion funcional web")
public class ValidarTituloWebTest {

    @Test
    @DisplayName("Validar el titulo de la pagina Selenium")
    public void validarTituloPagina() {

        WebDriver driver = new ChromeDriver();

        try {

            driver.manage().window().maximize();

            driver.get("https://www.selenium.dev/");

            String tituloActual = driver.getTitle();
            String tituloEsperado = "Selenium";

            System.out.println("==========================");
            System.out.println("PRUEBA WEB - GRUPO 02");
            System.out.println("==========================");
            System.out.println("Titulo actual: " + tituloActual);
            System.out.println("Texto esperado: " + tituloEsperado);

            assertTrue(
                    tituloActual.contains(tituloEsperado),
                    "El titulo no contiene el texto esperado"
            );

            System.out.println("RESULTADO: PRUEBA EXITOSA");

        } finally {

            driver.quit();

            System.out.println("Navegador cerrado correctamente");
        }
    }
}