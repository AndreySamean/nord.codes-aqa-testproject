package com.example.aqa.tests;

import com.example.aqa.helpers.*;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.example.aqa.config.TestConfig.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Валидационные тесты")
class ValidationTests {

    @Test
    @DisplayName("Токен длинной 31 символ - ошибка")
    void token_With31Characters_ShouldFailValidation() {
        Response response = ApiClient.login(TestData.generateInvalidShortToken());
        assertAll(
                () -> assertEquals(400, response.getStatusCode(), "Status code should be 400"),
                () -> assertEquals("ERROR", response.jsonPath().getString("result"), "Result should be ERROR"),
                () -> assertNotNull(response.jsonPath().getString("message"), "Error message should not be null")
        );
    }

    @Test
    @DisplayName("Токен длинной 33 символа - ошибка")
    void token_With33Characters_ShouldFailValidation() {
        Response response = ApiClient.login(TestData.generateInvalidLongToken());
        assertAll(
                () -> assertEquals(400, response.getStatusCode(), "Status code should be 400"),
                () -> assertEquals("ERROR", response.jsonPath().getString("result"), "Result should be ERROR"),
                () -> assertNotNull(response.jsonPath().getString("message"), "Error message should not be null")
        );
    }

    @Test
    @DisplayName("Токен в нижнем регистре - ошибка")
    void token_WithLowerCase_ShouldFailValidation() {
        Response response = ApiClient.login(TestData.generateInvalidLowerCaseToken());
        assertAll(
                () -> assertEquals(400, response.getStatusCode(), "Status code should be 400"),
                () -> assertEquals("ERROR", response.jsonPath().getString("result"), "Result should be ERROR"),
                () -> assertNotNull(response.jsonPath().getString("message"), "Error message should not be null")
        );
    }

    @Test
    @DisplayName("Токен длинной 33 символа - ошибка")
    void token_WithNonHexCharacters_ShouldFailValidation() {
        Response response = ApiClient.login(TestData.generateInvalidNonHexToken());
        assertAll(
                () -> assertEquals(400, response.getStatusCode(), "Status code should be 400"),
                () -> assertEquals("ERROR", response.jsonPath().getString("result"), "Result should be ERROR"),
                () -> assertNotNull(response.jsonPath().getString("message"), "Error message should not be null")
        );
    }

    @Test
    @DisplayName("Некорректный apiKey - ошибка")
    void apiKey_WithInvalidKey_ShouldFail() {
        Response response = ApiClient.makeRequestWithApiKey(INVALID_KEY,
                TestData.generateUniqueToken(), LOGIN);
        assertAll(
                () -> assertEquals(401, response.getStatusCode(), "Status code should be 401"),
                () -> assertEquals("ERROR", response.jsonPath().getString("result"), "Result should be ERROR"),
                () -> assertNotNull(response.jsonPath().getString("message"), "Error message should not be null")
        );
    }

    @Test
    @DisplayName("Отсутствует apiKey - ошибка")
    void apiKey_WhenMissing_ShouldFail() {
        Response response = ApiClient.makeRequestWithoutApiKey(
                TestData.generateUniqueToken(), LOGIN);
        assertAll(
                () -> assertEquals(401, response.getStatusCode(), "Status code should be 401"),
                () -> assertEquals("ERROR", response.jsonPath().getString("result"), "Result should be ERROR"),
                () -> assertNotNull(response.jsonPath().getString("message"), "Error message should not be null")
        );
    }

    @Test
    @DisplayName("Некорректное название action - ошибка")
    void action_WithInvalidActionName_ShouldFail() {
        Response response = ApiClient.makeRequest(
                TestData.generateUniqueToken(), INVALID_ACTION);
        assertAll(
                () -> assertEquals(400, response.getStatusCode(), "Status code should be 400"),
                () -> assertEquals("ERROR", response.jsonPath().getString("result"), "Result should be ERROR"),
                () -> assertNotNull(response.jsonPath().getString("message"), "Error message should not be null")
        );
    }

    @Test
    @DisplayName("Некорректное название действия (в нижнем регистре) - ошибка")
    void action_WithLowerCaseAction_ShouldFail() {
        Response response = ApiClient.makeRequest(
                TestData.generateUniqueToken(), LOGIN_LOWER_CASE);
        assertAll(
                () -> assertEquals(400, response.getStatusCode(), "Status code should be 400"),
                () -> assertEquals("ERROR", response.jsonPath().getString("result"), "Result should be ERROR"),
                () -> assertNotNull(response.jsonPath().getString("message"), "Error message should not be null")
        );
    }
}