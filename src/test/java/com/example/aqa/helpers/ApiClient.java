package com.example.aqa.helpers;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import static com.example.aqa.config.TestConfig.*;
import static io.restassured.RestAssured.given;

public class ApiClient {

    private static boolean logResponses = true;

    @Step("Выполнить LOGIN с токеном: {token}")
    public static Response login(String token) {
        Response response = given()
                .spec(RequestSpecificationTemplates.withValidApiKey())
                .formParam("token", token)
                .formParam("action", LOGIN)
                .post();

        logResponse(LOGIN, response);
        return response;
    }

    @Step("Выполнить ACTION с токеном: {token}")
    public static Response action(String token) {
        Response response = given()
                .spec(RequestSpecificationTemplates.withValidApiKey())
                .formParam("token", token)
                .formParam("action", ACTION)
                .post();

        logResponse(ACTION, response);
        return response;
    }

    @Step("Выполнить LOGOUT с токеном: {token}")
    public static Response logout(String token) {
        Response response = given()
                .spec(RequestSpecificationTemplates.withValidApiKey())
                .formParam("token", token)
                .formParam("action", LOGOUT)
                .post();

        logResponse(LOGOUT, response);
        return response;
    }

    @Step("Выполнить запрос {action} с токеном: {token}")
    public static Response makeRequest(String token, String action) {
        Response response = given()
                .spec(RequestSpecificationTemplates.withValidApiKey())
                .formParam("token", token)
                .formParam("action", action)
                .post();

        logResponse(action, response);
        return response;
    }

    @Step("Выполнить запрос {action} с токеном: {token} и API ключом: {apiKey}")
    public static Response makeRequestWithApiKey(String apiKey, String token, String action) {
        Response response = given()
                .spec(RequestSpecificationTemplates.withApiKey(apiKey))
                .formParam("token", token)
                .formParam("action", action)
                .post();

        logResponse(action + " (custom API key)", response);
        return response;
    }

    public static Response makeRequestWithoutApiKey(String token, String action) {
        Response response = given()
                .spec(RequestSpecificationTemplates.withoutApiKey())
                .formParam("token", token)
                .formParam("action", action)
                .post();

        logResponse(action + " (no API key)", response);
        return response;
    }

    private static void logResponse(String action, Response response) {
        if (logResponses) {
            System.out.println("\n=== " + action + " RESPONSE ===");
            System.out.println("URL: " + response.getDetailedCookies());
            System.out.println("Status: " + response.getStatusCode());
            System.out.println("Body: " + response.getBody().asString());
            System.out.println("Headers: " + response.getHeaders());
            System.out.println("========================\n");
        }
    }
}