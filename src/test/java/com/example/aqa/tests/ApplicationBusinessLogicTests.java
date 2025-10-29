package com.example.aqa.tests;

import com.example.aqa.config.TestConfig;
import com.example.aqa.helpers.*;
import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тесты бизнес-логики приложения")
class ApplicationBusinessLogicTests {

    private WireMockServer wireMockServer;

    @BeforeEach
    void setup() {
        wireMockServer = new WireMockServer(TestConfig.WIREMOCK_PORT);
        wireMockServer.start();
        WireMock.configureFor(TestConfig.WIREMOCK_HOST, TestConfig.WIREMOCK_PORT);
        setupDefaultMocks();
    }

    @AfterEach
    void tearDown() {
        if (wireMockServer != null) wireMockServer.stop();
    }

    private void setupDefaultMocks() {
        stubFor(post(TestConfig.EXTERNAL_AUTH_PATH).willReturn(aResponse().withStatus(200)));
        stubFor(post(TestConfig.EXTERNAL_ACTION_PATH).willReturn(aResponse().withStatus(200)));
    }

    @Test
    @DisplayName("Логин с корректным токеном - успех")
    void login_WithValidToken_ShouldSucceed() {
        String token = TestData.generateUniqueToken();
        Response response = ApiClient.login(token);
        assertAll(
                () -> assertEquals(200, response.getStatusCode(), "Status code should be 200"),
                () -> assertEquals("OK", response.jsonPath().getString("result"), "Result should be OK")
        );
    }

    @Test
    @DisplayName("Действие после логина - успех")
    void action_AfterLogin_ShouldSucceed() {
        String token = TestData.generateUniqueToken();
        ApiClient.login(token);
        Response response = ApiClient.action(token);
        assertAll(
                () -> assertEquals(200, response.getStatusCode(), "Status code should be 200"),
                () -> assertEquals("OK", response.jsonPath().getString("result"), "Result should be OK")
        );    }

    @Test
    @DisplayName("Выход из системы после логина - успех")
    void logout_AfterLogin_ShouldSucceed() {
        String token = TestData.generateUniqueToken();
        ApiClient.login(token);
        Response response = ApiClient.logout(token);
        assertAll(
                () -> assertEquals(200, response.getStatusCode(), "Status code should be 200"),
                () -> assertEquals("OK", response.jsonPath().getString("result"), "Result should be OK")
        );    }

    @Test
    @DisplayName("Действие без логина - ошибка")
    void action_WithoutLogin_ShouldFail() {
        String token = TestData.generateUniqueToken();
        Response response = ApiClient.action(token);
        assertAll(
                () -> assertEquals(403, response.getStatusCode(), "Status code should be 403"),
                () -> assertEquals("ERROR", response.jsonPath().getString("result"), "Result should be ERROR"),
                () -> assertNotNull(response.jsonPath().getString("message"), "Error message should not be null")
        );
    }

    @Test
    @DisplayName("Выход из системы без логина - ошибка")
    void logout_WithoutLogin_ShouldFail() {
        String token = TestData.generateUniqueToken();
        Response response = ApiClient.logout(token);
        assertAll(
                () -> assertEquals(403, response.getStatusCode(), "Status code should be 403"),
                () -> assertEquals("ERROR", response.jsonPath().getString("result"), "Result should be ERROR"),
                () -> assertNotNull(response.jsonPath().getString("message"), "Error message should not be null")
        );    }

    @Test
    @DisplayName("Действие после выхода из системы - ошибка")
    void action_AfterLogout_ShouldFail() {
        String token = TestData.generateUniqueToken();
        ApiClient.login(token);
        ApiClient.logout(token);
        Response response = ApiClient.action(token);
        assertAll(
                () -> assertEquals(403, response.getStatusCode(), "Status code should be 403"),
                () -> assertEquals("ERROR", response.jsonPath().getString("result"), "Result should be ERROR"),
                () -> assertNotNull(response.jsonPath().getString("message"), "Error message should not be null")
        );    }
}