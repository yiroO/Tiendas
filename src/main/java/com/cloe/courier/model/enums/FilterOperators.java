package com.cloe.courier.model.enums;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Getter
public enum FilterOperators {
    EQUALS("equals"),
    NOT_EQUALS("notEquals"),
    CONTAINS("contains"),
    GT("gt"),
    GTE("gte"),
    LT("lt"),
    LTE("lte"),
    START_WITH("startWith"),
    END_WITH("endWith"),
    IS_NULL("isNull"),
    IS_NOT_NULL("isNotNull"),
    IS_FALSE("isFalse"),
    IS_TRUE("isTrue"),
    IS_ANY_OF("isAnyOf");

    private final String value;

    private static final Map<String, FilterOperators> STRING_TO_ENUM = new HashMap<>();
    private static final Map<FilterOperators, String> ENUM_TO_STRING = new HashMap<>();

    static {
        for (FilterOperators operator : values()) {
            STRING_TO_ENUM.put(operator.value, operator);
            ENUM_TO_STRING.put(operator, operator.value);
        }
    }

    FilterOperators(String value) {
        this.value = value;
    }

    // Method to get the value (e.g. "isAnyOf" from IS_ANY_OF)
    public String getValue() {
        return value;
    }

    // Method to get the enum from the value (e.g. IS_ANY_OF from "isAnyOf")
    public static FilterOperators fromString(String value) {
        return STRING_TO_ENUM.get(value);
    }

    // Method to get the value from the enum (e.g. "isAnyOf" from IS_ANY_OF)
    public static String fromEnum(FilterOperators operator) {
        return ENUM_TO_STRING.get(operator);
    }

    // Optional method to get the enum from its name, although Enum already has name() by default
    public static FilterOperators fromEnumName(String name) {
        return FilterOperators.valueOf(name);
    }
}
