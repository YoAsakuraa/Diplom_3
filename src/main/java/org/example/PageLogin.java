package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PageLogin extends BaseMetods {
    public static final String LOGIN_URL_SIGN_IN_BUTTON = "https://stellarburgers.nomoreparties.site/login";
    private final By fieldEmail = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By fieldPassword = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By ButtonPageLogin = By.xpath("//button[text()='Войти']");


    public PageLogin(WebDriver driver) {
        super(driver);
    }

    public void LoginWithValidData(String email , String password ) {
        SendKeys(fieldEmail,email);
        SendKeys(fieldPassword,password);
        click(ButtonPageLogin);
    }

    public void checkRedirect() {
        // Ждем изменения URL
        wait.until(ExpectedConditions.urlToBe("https://stellarburgers.nomoreparties.site/"));
        System.out.println("Произошел переход на другую страницу, вход успешный");
    }


}
