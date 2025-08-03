package com.github.darksonic300.rosyos_pyromancy.recipe;

import net.minecraft.util.StringRepresentable;

public enum PyroBookCategory implements StringRepresentable {
    FIRE("fire"),
    NETHER("nether"),
    ROCK("rock"),
    UNKNOWN("unknown");

    /**
     * Warning for "deprecation" is suppressed because using {@link StringRepresentable.EnumCodec} is necessary.
     */
    @SuppressWarnings("deprecation")
    public static final StringRepresentable.EnumCodec<PyroBookCategory> CODEC = StringRepresentable.fromEnum(PyroBookCategory::values);
    private final String name;

    PyroBookCategory(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return this.name;
    }
}
