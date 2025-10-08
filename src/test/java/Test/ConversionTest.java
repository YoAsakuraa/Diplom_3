package Test;

import Steps.CreatingUserSteps;
import Steps.DeleteStep;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.restassured.response.Response;
import jdk.jfr.Description;
import org.example.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.example.PageMain.MAIN_URL_SIGN_IN_BUTTON;
import static org.example.PageProfile.PROFILE_URL_SIGN_IN_BUTTON;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ConversionTest {
    private WebDriver driver;
    private BaseMetods baseMetods;
    private SiteHeader siteHeader;
    private PageMain pageMain;
    private CreatingUserSteps creatingUserSteps;
    private static DeleteStep deleteStep;

    private static String authToken;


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

        baseMetods = new BaseMetods(driver);
        siteHeader = new SiteHeader(driver);
        pageMain = new PageMain(driver);
        creatingUserSteps = new CreatingUserSteps(driver);
        deleteStep = new DeleteStep();

        // Восстанавливаем токен в localStorage если он есть
        if (authToken != null) {
            driver.get(MAIN_URL_SIGN_IN_BUTTON);
            ((JavascriptExecutor) driver)
                    .executeScript("localStorage.setItem('accessToken', arguments[0]);", authToken);
            driver.navigate().refresh();
        }
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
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
        // Создаем пользователя через API
        Response response = creatingUserSteps.createUserSuccessful();
        String token = response.jsonPath().getString("accessToken");


        authToken = token;

        System.out.println("✅ Пользователь авторизован через API, токен: " + token.substring(0, 20) + "...");
    }

    @Test
    @Description("Проверка перехода в личный кабинет ")
    public void ConversionLoginYourAccount() {
        driver.get(MAIN_URL_SIGN_IN_BUTTON);
        siteHeader.clickButtonPersonalOffice();
        baseMetods.checkRedirect(PROFILE_URL_SIGN_IN_BUTTON);
    }

    @Test
    @Description("Проверка перехода в конструктор из личного кабинета ")
    public void ConversionLoginYourAccountToTheDesigner()  {
        driver.get(MAIN_URL_SIGN_IN_BUTTON);
        siteHeader.clickButtonPersonalOffice();
        baseMetods.checkRedirect(PROFILE_URL_SIGN_IN_BUTTON);
        siteHeader.clickButtonDesigner();
        baseMetods.checkRedirect(MAIN_URL_SIGN_IN_BUTTON);
    }

    @Test
    @Description("Проверка перехода в конструктор из личного кабинета ")
    public void ConversionLoginYourAccountToTheLogo()  {
        driver.get(MAIN_URL_SIGN_IN_BUTTON);
        siteHeader.clickButtonPersonalOffice();
        baseMetods.checkRedirect(PROFILE_URL_SIGN_IN_BUTTON);
        siteHeader.clickButtonLogo();
        baseMetods.checkRedirect(MAIN_URL_SIGN_IN_BUTTON);
    }

    @Test
    @Description("Проверка перехода в конструктор из личного кабинета ")
    //Не знаю баг ли это или особенность приложения что он не может открыть профиль даже с токином ,скорее всего особенность так как ему лог пароль нужен для входа туда, но белый экран в итоге точно быть не должен
    public void ConversionLoginYourAccountToTheDesignerError()  {
        driver.get(PROFILE_URL_SIGN_IN_BUTTON);
        siteHeader.clickButtonDesigner();
        baseMetods.checkRedirect(MAIN_URL_SIGN_IN_BUTTON);
    }

    @Test
    @Description("Проверка навигации к разделу 'Булки'")
    public void scrollToBreadSectionTest() throws InterruptedException {
        driver.get(MAIN_URL_SIGN_IN_BUTTON);

        // 1. Проверяем что БУЛКИ изначально видны
        assertTrue(pageMain.isTextBreadInViewport(), "Булки должны быть видны изначально");

        // 2. Кликаем "Начинки" - скроллим вниз
        pageMain.clickButtonToppings();
        Thread.sleep(2000);

        // 3. Проверяем что БУЛКИ теперь НЕ видны (уехали вверх)
        assertFalse(pageMain.isTextBreadInViewport(), "Булки должны скрыться после скролла к Начинкам");


        // 5. Кликаем "Булки" - скроллим обратно вверх
        pageMain.clickButtonBread();
        Thread.sleep(2000);

        // 6. Проверяем что БУЛКИ снова видны
        assertTrue(pageMain.isTextBreadInViewport(), "Булки должны снова быть видны после скролла вверх");
    }

    @Test
    @Description("Проверка навигации к разделу 'Соусы'")
    public void scrollToSaucesSectionTest() throws InterruptedException {
        driver.get(MAIN_URL_SIGN_IN_BUTTON);

        // 1. Проверяем что СОУСЫ изначально видны
        assertTrue(pageMain.isTextSauceInViewport(), "Соусы должны быть видны изначально");

        // 2. Кликаем "Начинки" - скроллим вниз
        pageMain.clickButtonToppings();
        Thread.sleep(2000);

        // 3. Проверяем что СОУСЫ теперь НЕ видны (уехали вверх)
        assertFalse(pageMain.isTextSauceInViewport(), "Соусы должны скрыться после скролла к Начинкам");


        // 5. Кликаем "Соусы" - скроллим обратно вверх
        pageMain.clickButtonSauce();
        Thread.sleep(2000);

        // 6. Проверяем что СОУСЫ снова видны
        assertTrue(pageMain.isTextSauceInViewport(), "Соусы должны снова быть видны после скролла вверх");
    }

    @Test
    @Description("Проверка навигации к разделу 'Начинки'")
    public void scrollToToppingsSectionTest() throws InterruptedException {
        driver.get(MAIN_URL_SIGN_IN_BUTTON);

        // 1. Проверяем что НАЧИНКИ изначально НЕ видны
        assertFalse(pageMain.isTextToppingsInViewport(), "Начинки не должны быть видны изначально");

        // 2. Кликаем "Начинки" - скроллим вниз
        pageMain.clickButtonToppings();
        Thread.sleep(2000);

        // 3. Проверяем что НАЧИНКИ теперь видны
        assertTrue(pageMain.isTextToppingsInViewport(), "Начинки должны появиться после скролла ");


        // 5. Кликаем "Булки" - скроллим обратно вверх
        pageMain.clickButtonBread();
        Thread.sleep(2000);

        // 6. Проверяем что НАЧИНКИ снова НЕ видны
        assertFalse(pageMain.isTextToppingsInViewport(), "Начинки должны снова быть не видны после скролла вверх");
    }
}
