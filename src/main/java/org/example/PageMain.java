package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PageMain extends BasePage {
    public static final String MAIN_URL_SIGN_IN_BUTTON = "https://stellarburgers.nomoreparties.site/";
    private final By buttonPersonalOffice = By.xpath("//p[text()='Личный Кабинет']");
    private final By buttonLoginYourAccount = By.xpath("//button[text()='Войти в аккаунт']");


    public PageMain(WebDriver driver) {
        super(driver);
    }

    public void clickButtonPersonalOffice() {
        click(buttonPersonalOffice);
    }

    public void clickButtonLoginYourAccount() {
        click(buttonLoginYourAccount);
    }
}
