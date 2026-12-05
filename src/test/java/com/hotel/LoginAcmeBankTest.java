package com.hotel;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LoginAcmeBankTest {

    WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        String ruta = new File("src/test/resources/login_acmebank.html")
                .getAbsoluteFile().toURI().toString();
        driver.get(ruta);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void configuracion_navegaALaPaginaDeLogin() {
        assertEquals("ACME Bank - Login", driver.getTitle());
    }

    @Test
    void escenario1_loginExitoso_muestraBienvenidaAdmin() {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("12345");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();

        assertEquals("Bienvenido, admin", mensaje);
    }

    @Test
    void escenario2_credencialesInvalidas_muestraMensajeDeError() {
        driver.findElement(By.id("username")).sendKeys("usuarioX");
        driver.findElement(By.id("password")).sendKeys("claveIncorrecta");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();

        assertEquals("Credenciales inválidas", mensaje);
    }

    @Test
    void escenario3_camposVacios_muestraMensajeDeObligatorios() {
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();

        assertEquals("Todos los campos son obligatorios", mensaje);
    }

}