package org.example.model;

public enum CarCategory {
    ECONOMY("Эконом"),
    COMFORT("Комфорт"),
    PREMIUM("Премиум"),
    SUV("Внедорожник");

    private final String title;

    CarCategory(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public static CarCategory fromString(String value) {
        return CarCategory.valueOf(value.trim().toUpperCase());
    }
}
