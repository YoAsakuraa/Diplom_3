package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class WindowRegistrationLocator extends BasePage {

    public WindowRegistrationLocator(WebDriver driver) {
        super(driver);
    }

    private final By fieldName = By.xpath("//label[text()='Имя']/following-sibling::input");
    private final By fieldEmail = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By fieldPassword = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By buttonRegistration =By.xpath("//button[text()='Зарегистрироваться']");
    private final By textIncorrectPassword =By.xpath("//p[text()='Некорректный пароль']");

    public void registerWithValidData() {
        String name = GenerateData.getName();
        String email = GenerateData.getEmail();
        String password = GenerateData.getPassword();
        SendKeys(fieldName,name);
        SendKeys(fieldEmail,email);
        SendKeys(fieldPassword,password);
        click(buttonRegistration);
    }

    public void registerWithInvalidPassword() {
        String name = GenerateData.getName();
        String email = GenerateData.getEmail();
        String password = "Test5";
        SendKeys(fieldName,name);
        SendKeys(fieldEmail,email);
        SendKeys(fieldPassword,password);
        click(buttonRegistration);
    }
    public String GetTextIncorrectPassword() {
        return getText(textIncorrectPassword);
    }

    public void checkRedirect() {
        // Ждем изменения URL
        wait.until(ExpectedConditions.urlToBe("https://stellarburgers.nomoreparties.site/login"));
        System.out.println("Произошел переход на другую страницу, регистрация успешна");
    }

}
