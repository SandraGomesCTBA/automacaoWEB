package br.com.chronos.automacaoWeb;

import br.com.chronos.core.Driver;
import io.github.bonigarcia.wdm.WebDriverManager;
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

    @Before
    public  void inicializaTeste(){
       driverWeb = new Driver("chrome");
       driver = driverWeb.getDriver();
       driver.get("https://www.chronosacademy.com.br/");
    }

    @Test
    public void primeiroTeste() {
       // String xpathTitulo = "/html/body/div/div/section[2]/div[3]/div/div/div[1]/div/h4";
        String xpathTitulo = "//section[2]//h4";
        WebElement textTitulo = driver.findElement(By.xpath(xpathTitulo));
        String titulo = textTitulo.getText();

        assertEquals("Porque Tempo É Conhecimento.", titulo);
    }

    @Test
    public void segundoTeste(){
       //String xpathBotao ="/html/body/div/div/section[2]/div[3]/div/div/div[2]/div/div/a/span";
      String xpathBotao ="//section[2]/div[3]//a";

       WebElement btntTitulo = driver.findElement(By.xpath(xpathBotao));
       btntTitulo.click();

       String xpathTitulo = "//*[@id=\"block-214\"]/div/div/div/div[1]/div/div";
       WebElement h2Titulo = driver.findElement(By.xpath(xpathTitulo));

       assertEquals("Conheça todos os nossos cursos.", h2Titulo.getText());

    }

    @After
    public void finalizaTeste() {
        // Fecha o navegador e finaliza o serviço
        driver.quit();
    }
}
