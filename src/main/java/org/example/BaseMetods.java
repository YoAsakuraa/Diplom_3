package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BaseMetods {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BaseMetods(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    //Клик
    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }
    //Ввод текста
    protected void SendKeys(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        String currentValue = element.getAttribute("value");

        if (currentValue != null && !currentValue.isEmpty()) {
            element.clear();
        }

        element.sendKeys(text);
    }

    protected String getText(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return element.getText();
    }
    public void checkRedirect(String address) {
        // Ждем изменения URL
        wait.until(ExpectedConditions.urlToBe(address));
        System.out.println("Произошел переход на другую страницу");
    }

}
