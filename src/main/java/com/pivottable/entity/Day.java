package com.pivottable.entity;

import io.jmix.core.metamodel.datatype.EnumClass;

import org.springframework.lang.Nullable;


public enum Day implements EnumClass<String> {

    MONDAY("A"),
    TUESDAY("B"),
    WEDNESDAY("C"),
    THURSDAY("D"),
    FRIDAY("E"),
    SATURDAY("F"),
    SUNDAY("G");

    private final String id;

    Day(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static Day fromId(String id) {
        for (Day at : Day.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}