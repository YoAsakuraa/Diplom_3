import io.github.bonigarcia.wdm.WebDriverManager;
import jdk.jfr.Description;
import org.example.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.example.PageForgotPassword.FORGOT_PASSWORD_URL_SIGN_IN_BUTTON;
import static org.example.PageMain.MAIN_URL_SIGN_IN_BUTTON;
import static org.example.PageRegistration.REGISTRATION_URL_SIGN_IN_BUTTON;


@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LoginTest {
    private WebDriver driver;
    private PageMain pageMain;
    private PageLogin pageLogin;
    private PageRegistration pageRegistration;
    private PageForgotPassword pageForgotPassword;

    private static String savedEmail;
    private static String savedPassword;


    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        pageMain = new PageMain(driver);
        pageLogin = new PageLogin(driver);
        pageRegistration = new PageRegistration(driver);
        pageForgotPassword = new PageForgotPassword(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit(); // Закрытие браузера
        }
    }

    @Test
    @Order(1)
    public void registerWithValidData() {
        driver.get("https://stellarburgers.nomoreparties.site/register");
        String name = GenerateData.getName();
        savedEmail = GenerateData.getEmail();
        savedPassword = GenerateData.getPassword();

        pageRegistration.registerWithValidDataNotGeneration(name , savedEmail , savedPassword);
        pageRegistration.checkRedirect();

    }

    @Test
    @Description("Авторизация по кнопке 'Войти в аккаунт' на главной странице ")
    public void AuthorizationByButtonLoginYourAccount() {
        driver.get(MAIN_URL_SIGN_IN_BUTTON);
        pageMain.clickButtonLoginYourAccount();
       pageLogin.LoginWithValidData(savedEmail , savedPassword);
        pageLogin.checkRedirect();

    }

    @Test
    @Description("Авторизация по кнопке 'Личный кабинет' на главной странице")
    public void AuthorizationByButtonPersonalOffice() {
        driver.get(MAIN_URL_SIGN_IN_BUTTON);
        pageMain.clickButtonPersonalOffice();
        pageLogin.LoginWithValidData(savedEmail , savedPassword);
        pageLogin.checkRedirect();

    }

    @Test
    @Description("Авторизация по кнопке 'Войти' на странице регистрации ")
    public void AuthorizationByButtonPageRegistration() {
        driver.get(REGISTRATION_URL_SIGN_IN_BUTTON);
        pageRegistration.clickButtonPageLogin();
        pageLogin.LoginWithValidData(savedEmail , savedPassword);
        pageLogin.checkRedirect();

    }

    @Test
    @Description("Авторизация по кнопке 'Войти' на странице восстановление пароля ")
    public void AuthorizationByButtonPageForgotPassword() {
        driver.get(FORGOT_PASSWORD_URL_SIGN_IN_BUTTON);
        pageForgotPassword.clickButtonPageLogin();
        pageLogin.LoginWithValidData(savedEmail , savedPassword);
        pageLogin.checkRedirect();

    }




}
