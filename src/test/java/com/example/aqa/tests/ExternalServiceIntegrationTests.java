package com.example.aqa.tests;

import com.example.aqa.config.TestConfig;
import com.example.aqa.helpers.*;
import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

@DisplayName("Тесты интеграции с внешним сервисом")
class ExternalServiceIntegrationTests {

    private WireMockServer wireMockServer;

    @BeforeEach
    void setup() {
        wireMockServer = new WireMockServer(TestConfig.WIREMOCK_PORT);
        wireMockServer.start();
        WireMock.configureFor(TestConfig.WIREMOCK_HOST, TestConfig.WIREMOCK_PORT);
    }

    @AfterEach
    void tearDown() {
        if (wireMockServer != null) {
            wireMockServer.stop();
        }
    }

    @Test
    @DisplayName("Логин отправляет запрос на внешний сервис и получает ответ - успех")
    void login_ShouldCallExternalAuthService_ShouldSucceed() {
        String token = TestData.generateUniqueToken();
        stubFor(post(TestConfig.EXTERNAL_AUTH_PATH)
                .willReturn(aResponse()
                        .withStatus(200)));
        Response response = ApiClient.login(token);
        verify(postRequestedFor(urlEqualTo(TestConfig.EXTERNAL_AUTH_PATH))
                .withHeader("Content-Type", containing("application/x-www-form-urlencoded"))
                .withRequestBody(containing("token=" + token)));
        assertEquals(200, response.getStatusCode());
    }

    @Test
    @DisplayName("Действие отправляет запрос на внешний сервис и получает ответ - успех")
    void action_ShouldCallExternalDoActionService_ShouldSucceed() {
        String token = TestData.generateUniqueToken();
        stubFor(post(TestConfig.EXTERNAL_AUTH_PATH)
                .willReturn(aResponse()
                        .withStatus(200)));
        stubFor(post(TestConfig.EXTERNAL_ACTION_PATH)
                .willReturn(aResponse()
                        .withStatus(200)));
        ApiClient.login(token);
        Response actionResponse = ApiClient.action(token);
        verify(postRequestedFor(urlEqualTo(TestConfig.EXTERNAL_ACTION_PATH))
                .withHeader("Content-Type", containing("application/x-www-form-urlencoded"))
                .withRequestBody(containing("token=" + token)));
        assertEquals(200, actionResponse.getStatusCode());
    }

    @Test
    @DisplayName("Аутентификация на внешнем сервисе возвращает приложению ошибку")
    void whenExternalAuthReturnsErrorCode_ShouldReturnError() {
        String token = TestData.generateUniqueToken();
        stubFor(post(TestConfig.EXTERNAL_AUTH_PATH)
                .willReturn(aResponse()
                        .withStatus(500)));
        Response response = ApiClient.login(token);
        verify(postRequestedFor(urlEqualTo(TestConfig.EXTERNAL_AUTH_PATH))
                .withHeader("Content-Type", containing("application/x-www-form-urlencoded"))
                .withRequestBody(containing("token=" + token)));
        assertEquals(500, response.getStatusCode());
    }

    @Test
    @DisplayName("Действие на внешнем сервисе возвращает приложению ошибку")
    void whenExternalDoActionReturnsErrorCode_ShouldReturnError() {
        String token = TestData.generateUniqueToken();
        stubFor(post(TestConfig.EXTERNAL_AUTH_PATH)
                .willReturn(aResponse().withStatus(200)));
        stubFor(post(TestConfig.EXTERNAL_ACTION_PATH)
                .willReturn(aResponse()
                        .withStatus(403)));
        ApiClient.login(token);
        Response actionResponse = ApiClient.action(token);
        verify(postRequestedFor(urlEqualTo(TestConfig.EXTERNAL_ACTION_PATH))
                .withHeader("Content-Type", containing("application/x-www-form-urlencoded"))
                .withRequestBody(containing("token=" + token)));
        assertEquals(500, actionResponse.getStatusCode());
    }
}