package Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.PageRegistration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.example.PageLogin.LOGIN_URL_SIGN_IN_BUTTON;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RegistrationTest {
    private WebDriver driver;
    private PageRegistration pageRegistration;

    @BeforeEach
    public void setUp() {
        String browser = System.getProperty("browser", "yandex");
        ChromeOptions options = new ChromeOptions();
        if (browser.equals("yandex")) {
            System.setProperty("webdriver.chrome.driver", "src/test/resources/chromedriver.exe");
            options.setBinary("C:\\Users\\Admin\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe");
        } else {
            WebDriverManager.chromedriver().setup();
        }
        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.get("https://stellarburgers.nomoreparties.site/register");
        pageRegistration = new PageRegistration(driver);
    }
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit(); // Закрытие браузера
        }
    }

    @Test
    public void registerWithValidData() {
        pageRegistration.registerWithValidData();
        pageRegistration.checkRedirect(LOGIN_URL_SIGN_IN_BUTTON);
    }

    @Test
    public void registerWithInvalidPassword() {
        pageRegistration.registerWithInvalidPassword();
        String actual = pageRegistration.GetTextIncorrectPassword();
        assertEquals("Минимальный пароль — шесть символов", actual,
                "Текст ошибки не совпадает");

    }
}