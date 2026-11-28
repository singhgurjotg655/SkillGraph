package com.skillgraph.model;

public class Skill {
    private final String name;
    private final int requiredLevel;
    private final int importance;

    public Skill(String name, int requiredLevel, int importance) {
        this.name = name;
        this.requiredLevel = requiredLevel;
        this.importance = importance;
    }

    public String getName() {
        return name;
    }

    public int getRequiredLevel() {
        return requiredLevel;
    }

    public int getImportance() {
        return importance;
    }
}
