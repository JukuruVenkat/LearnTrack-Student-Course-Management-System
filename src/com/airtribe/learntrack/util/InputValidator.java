package com.airtribe.learntrack.util;

public class InputValidator {

    private InputValidator() {
        // prevent instantiation
    }

    public static boolean isValidMenuOption(int option, int min, int max) {
        return option >= min && option <= max;
    }

    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

}
