package com.example.aqa.helpers;

import com.example.aqa.config.TestConfig;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class RequestSpecificationTemplates {
    private static final RequestSpecification BASE_SPEC = new RequestSpecBuilder()
            .setBaseUri(TestConfig.BASE_URL)
            .setBasePath(TestConfig.ENDPOINT)
            .setContentType(ContentType.URLENC)
            .addHeader("Accept", "application/json")
            .build();

    public static RequestSpecification withValidApiKey() {
        return new RequestSpecBuilder()
                .addRequestSpecification(BASE_SPEC)
                .addHeader("X-Api-Key", TestConfig.VALID_API_KEY)
                .build();
    }

    public static RequestSpecification withApiKey(String apiKey) {
        return new RequestSpecBuilder()
                .addRequestSpecification(BASE_SPEC)
                .addHeader("X-Api-Key", apiKey)
                .build();
    }

    public static RequestSpecification withoutApiKey() {
        return BASE_SPEC;
    }
}