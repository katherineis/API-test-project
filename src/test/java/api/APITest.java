//Тест отправляет запрос GET https://jsonplaceholder.typicode.com/posts/1,
//логирует запрос и ответ, проверяет, что код ответа — 200,
//id равен 1, а userId — положительное число.


package api;

import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class APITest {

    @Test
    void checkStatusCodeAndBody() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        given()                                             // начало описания запроса (задаём заголовки, параметры, тело)
                .log().all()                                // логируем всё о запросе (чтобы видеть, что именно отправляется)
                .when()                                     // указывает, что сейчас будем выполнять запрос
                .get("/posts/1")                         // делаем GET-запрос к /posts/1
                .then()                                     // переходим к проверкам ответа
                .log().all()                                // выводим в лог всё, что пришло в ответ
                .statusCode(200)                         // проверяем, что HTTP-код равен 200 (успешный запрос)
                .body("id", equalTo(1))         // проверяем, что поле id в JSON равно 1
                .body("userId", greaterThan(0));  // проверяем, что userId больше 0
    }
}
