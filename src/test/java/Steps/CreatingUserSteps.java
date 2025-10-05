package Steps;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.example.GenerateData;
import org.openqa.selenium.WebDriver;

import static io.restassured.RestAssured.given;

public class CreatingUserSteps {
    public CreatingUserSteps(WebDriver driver) {
    }

    @Step("Создание пользователя")
    public Response createUserSuccessful(String body) {
        if (body == null) {
            body = GenerateData.generateUniqueBodyCreatedUser();
        }
        return given()
                .contentType(ContentType.JSON)
                .body(body)
                .log().all() // логируем запрос
                .when()
                .post("https://stellarburgers.nomoreparties.site/api/auth/register")
                .then()
                .log().all() // логируем ответ
                .extract()
                .response();
    }

    @Step("Создание курьера со случайными данными")
    public Response createUserSuccessful() {
        return createUserSuccessful(null);
    }
}
