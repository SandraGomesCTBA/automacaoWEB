package br.com.chronos.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CursoPage {
    private WebDriver driver;


    public CursoPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitulo2() {
        String xpathTitulo = "//*[@id=\"block-214\"]/div/div/div/div[1]/div/div";
        WebElement h2Titulo = driver.findElement(By.xpath(xpathTitulo));
        return  h2Titulo.getText();

    }


}
