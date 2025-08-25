package com.pet.clinic.entity;

import java.util.Locale;

public enum PetTypeKind {
    DOG(1, "Dog"),
    CAT(2, "Cat"),
    BIRD(3, "Bird"),
    FISH(4, "Fish"),
    REPTILE(5, "Reptile"),
    RABBIT(6, "Rabbit"),
    OTHER(99, "Other");

    private final int code;
    private final String label;

    PetTypeKind(int code, String label) {
        this.code = code;
        this.label = label;
    }

    public int getCode() { return code; }
    public String getLabel() { return label; }

    public static PetTypeKind fromCodeOrDefault(Integer code) {
        if (code == null) return OTHER;
        for (var v : values()) if (v.code == code) return v;
        return OTHER;
    }

    public static PetTypeKind fromName(String name) {
        return PetTypeKind.valueOf(name.toUpperCase(Locale.ROOT));
    }
}

