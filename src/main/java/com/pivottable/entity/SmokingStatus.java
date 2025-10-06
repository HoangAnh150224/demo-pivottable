package com.pivottable.entity;

import io.jmix.core.metamodel.datatype.EnumClass;

import org.springframework.lang.Nullable;


public enum SmokingStatus implements EnumClass<String> {

    YES("YES"),
    NO("NO");

    private final String id;

    SmokingStatus(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static SmokingStatus fromId(String id) {
        for (SmokingStatus at : SmokingStatus.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}