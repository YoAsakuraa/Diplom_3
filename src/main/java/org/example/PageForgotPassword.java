package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PageForgotPassword extends BaseMetods {
    public static final String FORGOT_PASSWORD_URL_SIGN_IN_BUTTON = "https://stellarburgers.nomoreparties.site/forgot-password";
    private final By signInButtonForgotPage = By.xpath("//a[text()='Войти']");


    public PageForgotPassword(WebDriver driver) {
        super(driver);
    }

    public void clickButtonPageLogin() {
        click(signInButtonForgotPage);
    }
}
