package com.skillgraph.model;

import com.skillgraph.datastructures.CustomHashMap;
import java.util.*;

public class StudentProfile {
    private final CustomHashMap<String, Integer> levels = new CustomHashMap<>();

    public void setLevel(String skill, int level) {
        if (level < 0 || level > 100)
            throw new IllegalArgumentException("Proficiency must be between 0 and 100.");
        levels.put(skill, level);
    }

    public int getLevel(String skill) {
        Integer value = levels.get(skill);
        return value == null ? 0 : value;
    }

    public Set<String> getSkills() {
        return levels.keySet();
    }

    public Map<String, Integer> asMap() {
        Map<String, Integer> copy = new LinkedHashMap<>();
        for (String key : levels.keySet())
            copy.put(key, levels.get(key));
        return copy;
    }
}
