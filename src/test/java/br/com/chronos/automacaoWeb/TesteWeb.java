package br.com.chronos.automacaoWeb;

import br.com.chronos.core.Driver;
import br.com.chronos.pages.CursoPage;
import br.com.chronos.pages.PrincipalPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.jspecify.annotations.NonNull;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.assertEquals;

public class TesteWeb {
    //declarar variavel Global
    WebDriver driver;
    Driver driverWeb;
    PrincipalPage principalPage;
    CursoPage cursoPage;

    @Before
    public  void inicializaTeste(){
       driverWeb = new Driver("chrome");
       driver = driverWeb.getDriver();
       driver.get("https://www.chronosacademy.com.br/");

       principalPage = new PrincipalPage(driver);

    }

    @Test
    public void primeiroTeste() {
       // String xpathTitulo = "/html/body/div/div/section[2]/div[3]/div/div/div[1]/div/h4";

     //   principalPage.clickBotao();
        String titulo = principalPage.getTitulo();

        assertEquals("Porque Tempo É Conhecimento.", titulo);
    }


    @Test
    public void segundoTeste(){
       //String xpathBotao ="/html/body/div/div/section[2]/div[3]/div/div/div[2]/div/div/a/span";
        principalPage.clickBotao();
        cursoPage = new CursoPage(driver);

        String titulo = cursoPage.getTitulo2();

        assertEquals("Conheça todos os nossos cursos.", titulo);

    }



    @After
    public void finalizaTeste() {
        // Fecha o navegador e finaliza o serviço
        driver.quit();
    }
}
