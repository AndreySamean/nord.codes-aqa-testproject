package com.example.aqa.helpers;

import java.util.UUID;

public class TestData {
    public static String generateUniqueToken() {
        return UUID.randomUUID().toString()
                .replace("-", "")
                .toUpperCase()
                .substring(0, 32);
    }

    public static String generateInvalidShortToken() {
        return "A".repeat(31);
    }

    public static String generateInvalidLongToken() {
        return "A".repeat(33);
    }

    public static String generateInvalidLowerCaseToken() {
        return "abcdef1234567890abcdef1234567890";
    }

    public static String generateInvalidNonHexToken() {
        return "GGGGGGGGGGGGGGGGGGGGGGGGGGGGGGGG";
    }
}