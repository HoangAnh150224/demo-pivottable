package com.pivottable.entity;

import io.jmix.core.metamodel.datatype.EnumClass;

import org.springframework.lang.Nullable;


public enum MealTime implements EnumClass<String> {

    LUNCH("LUNCH"),
    DINNER("DINNER");

    private final String id;

    MealTime(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static MealTime fromId(String id) {
        for (MealTime at : MealTime.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}