package YandexBrowser;

import Steps.CreatingUserSteps;
import Steps.DeleteStep;
import driver.YandexBrowserSetup;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.restassured.response.Response;
import jdk.jfr.Description;
import org.example.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.example.GenerateData.faker;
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
    private SiteHeader siteHeader;
    private static DeleteStep deleteStep;
    private static CreatingUserSteps creatingUserSteps ;

    private static String savedEmail;
    private static String authToken;
    private static String savedPassword;


    @BeforeEach
    public void setUp() {
        driver = YandexBrowserSetup.createYandexDriver();
        pageMain = new PageMain(driver);
        pageLogin = new PageLogin(driver);
        pageRegistration = new PageRegistration(driver);
        pageForgotPassword = new PageForgotPassword(driver);
        siteHeader = new SiteHeader(driver);
        deleteStep = new DeleteStep();
        creatingUserSteps = new CreatingUserSteps(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit(); // Закрытие браузера
        }
    }

    @AfterAll
    public static void deleteUser() {
        deleteStep.deleteUser(authToken);
    }

    @Test
    @Order(1)
    @Description("Регистрируем  и сохраняем токен")
    public void registerAndAuthorization() {
        savedEmail = faker.internet().emailAddress();
        savedPassword = faker.internet().password();
        String name = faker.name().firstName();

        String body = String.format("{\"email\":\"%s\",\"password\":\"%s\",\"name\":\"%s\"}",
                savedEmail, savedPassword, name);

        // Создаем пользователя через API
        Response response = creatingUserSteps.createUserSuccessful(body);
        String token = response.jsonPath().getString("accessToken");
        authToken = token;
        System.out.println("✅ Пользователь авторизован через API, токен: " + token.substring(0, 20) + "...");
    }

    @Test
    @Description("Авторизация по кнопке 'Войти в аккаунт' на главной странице ")
    public void AuthorizationByButtonLoginYourAccount() {
        driver.get(MAIN_URL_SIGN_IN_BUTTON);
        pageMain.clickButtonLoginYourAccount();
        pageLogin.LoginWithValidData(savedEmail, savedPassword);
        pageLogin.checkRedirect();

    }

    @Test
    @Description("Авторизация по кнопке 'Личный кабинет' на главной странице")
    public void AuthorizationByButtonPersonalOffice() {
        driver.get(MAIN_URL_SIGN_IN_BUTTON);
        siteHeader.clickButtonPersonalOffice();
        pageLogin.LoginWithValidData(savedEmail, savedPassword);
        pageLogin.checkRedirect();

    }

    @Test
    @Description("Авторизация по кнопке 'Войти' на странице регистрации ")
    public void AuthorizationByButtonPageRegistration() {
        driver.get(REGISTRATION_URL_SIGN_IN_BUTTON);
        pageRegistration.clickButtonPageLogin();
        pageLogin.LoginWithValidData(savedEmail, savedPassword);
        pageLogin.checkRedirect();

    }

    @Test
    @Description("Авторизация по кнопке 'Войти' на странице восстановление пароля ")
    public void AuthorizationByButtonPageForgotPassword() {
        driver.get(FORGOT_PASSWORD_URL_SIGN_IN_BUTTON);
        pageForgotPassword.clickButtonPageLogin();
        pageLogin.LoginWithValidData(savedEmail, savedPassword);
        pageLogin.checkRedirect();

    }


}
