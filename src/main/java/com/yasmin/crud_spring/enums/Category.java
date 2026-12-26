package com.yasmin.crud_spring.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum Category {
    BACK_END("Back-end"), FRONT_END("Front-end");

    private final String value;

    Category(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    public static Category fromValue(String value) {
        for (Category category : values()) {
            if (category.value.equalsIgnoreCase(value)) {
                return category;
            }
        }
        throw new IllegalArgumentException("Unsupported category: " + value);
    }

    @Override
    public String toString() {
        return value;
    }
}