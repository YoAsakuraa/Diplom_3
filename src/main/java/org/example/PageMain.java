package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PageMain extends BaseMetods {
    public static final String MAIN_URL_SIGN_IN_BUTTON = "https://stellarburgers.nomoreparties.site/";

    private final By buttonLoginYourAccount = By.xpath("//button[text()='Войти в аккаунт']");
    private final By buttonSauce = By.xpath("//span[text()='Соусы']");
    private final By buttonBread = By.xpath("//span[text()='Булки']");
    private final By buttonToppings = By.xpath("//span[text()='Начинки']");
    private final By textSauce = By.xpath("//h2[text()='Соусы']");
    private final By textBread = By.xpath("//h2[text()='Булки']");
    private final By textToppings = By.xpath("//h2[text()='Начинки']");



    public PageMain(WebDriver driver) {
        super(driver);
    }

    public void clickButtonLoginYourAccount() {
        click(buttonLoginYourAccount);
    }
    public void clickButtonSauce() {
        click(buttonSauce);
    }
    public void clickButtonBread() {
        click(buttonBread);
    }
    public void clickButtonToppings() {
        click(buttonToppings);
    }



    public boolean isTextBreadInViewport() {
        try {
            WebElement element = driver.findElement(textBread);
            Point location = element.getLocation();
            int windowHeight = driver.manage().window().getSize().getHeight();

            // Элемент виден если его верхняя граница в пределах окна
            return location.getY() >= 0 && location.getY() < windowHeight;

        } catch (Exception e) {
            return false;
        }
    }

    public boolean isTextSauceInViewport() {
        try {
            WebElement element = driver.findElement(textSauce);
            Point location = element.getLocation();
            int windowHeight = driver.manage().window().getSize().getHeight();

            // Элемент виден если его верхняя граница в пределах окна
            return location.getY() >= 0 && location.getY() < windowHeight;

        } catch (Exception e) {
            return false;
        }
    }

    public boolean isTextToppingsInViewport() {
        try {
            WebElement element = driver.findElement(textToppings);
            Point location = element.getLocation();
            int windowHeight = driver.manage().window().getSize().getHeight();

            // Элемент виден если его верхняя граница в пределах окна
            return location.getY() >= 0 && location.getY() < windowHeight;

        } catch (Exception e) {
            return false;
        }
    }





}
