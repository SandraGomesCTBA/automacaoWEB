package br.com.chronos.automacaoWeb;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.assertEquals;

public class TesteWeb {
    @Test
    public void primeiroTeste(){
        WebDriverManager.chromedriver().setup();
        WebDriver chrome = new ChromeDriver();
        chrome.manage().window().maximize();

        chrome.get("https://www.chronosacademy.com.br/");
        String xpathTitulo = "/html/body/div/div/section[2]/div[3]/div/div/div[1]/div/h4";
        WebElement textTitulo = chrome.findElement(By.xpath(xpathTitulo));
        String titulo =textTitulo.getText();
        assertEquals("Porque Tempo É Conhecimento.",titulo);
        chrome.quit();


    }

}
