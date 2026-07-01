package br.com.chronos.pages;

import br.com.chronos.maps.PrincipalMap;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class PrincipalPage {
    private WebDriver driver;
    private PrincipalMap principalMap;


    public PrincipalPage(WebDriver driver) {
        this.driver = driver;
        principalMap = new PrincipalMap();
        PageFactory.initElements(driver,principalMap);
    }
    public String getTitulo() {
        return principalMap.textTitulo.getText();

    }

    public void clickBotao() {
        principalMap.btntTitulo.click();
    }

}
