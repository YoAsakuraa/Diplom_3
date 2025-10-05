package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SiteHeader  extends BaseMetods{
    private final By buttonDesigner = By.xpath("//p[contains(@class, 'AppHeader_header__linkText') and text()='Конструктор']");
    private final By buttonPersonalOffice = By.xpath("//p[text()='Личный Кабинет']");
    private final By buttonLogo = By.xpath("(//a[@href='/'])[2]");


    public SiteHeader(WebDriver driver) {
        super(driver);
    }

    public void clickButtonPersonalOffice() {
        click(buttonPersonalOffice);
    }

    public void clickButtonDesigner() {
        click(buttonDesigner);
    }
    public void clickButtonLogo() {
        click(buttonLogo);
    }


}
