package com.skillgraph.model;

import java.util.*;

public class Career {
    private final String name;
    private final Map<String, Skill> requirements = new LinkedHashMap<>();

    public Career(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addRequirement(String skill, int level, int importance) {
        requirements.put(skill, new Skill(skill, level, importance));
    }

    public Collection<Skill> getRequirements() {
        return requirements.values();
    }

    public Map<String, Skill> getRequirementMap() {
        return Collections.unmodifiableMap(requirements);
    }
}
