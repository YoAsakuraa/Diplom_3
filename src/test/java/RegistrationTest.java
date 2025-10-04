import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.WindowRegistrationLocator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class RegistrationTest {
    private WebDriver driver;
    private WindowRegistrationLocator windowRegistrationLocator; // только объявление

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://stellarburgers.nomoreparties.site/register");

        // ✅ ХОРОШО: создаем ПОСЛЕ инициализации driver
        windowRegistrationLocator = new WindowRegistrationLocator(driver);
    }
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit(); // Закрытие браузера
        }
    }

    @Test
    public void registerWithValidData() {
        windowRegistrationLocator.registerWithValidData();
        windowRegistrationLocator.checkRedirect();
    }

    @Test
    public void registerWithInvalidPassword() {
        windowRegistrationLocator.registerWithInvalidPassword();
        String actual = windowRegistrationLocator.GetTextIncorrectPassword();
        assertEquals("Минимальный пароль — шесть символов", actual,
                "Текст ошибки не совпадает");

    }
}