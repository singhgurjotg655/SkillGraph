package com.skillgraph.engine;

import com.skillgraph.model.*;
import com.skillgraph.datastructures.MinHeap;
import java.util.*;

public class SkillGapAnalyzer {
    public static class Gap {
        public final String skill;
        public final int current, required, importance;
        public final double priority;

        public Gap(String s, int c, int r, int i) {
            skill = s;
            current = c;
            required = r;
            importance = i;
            priority = (r - c) * i / 100.0;
        }

        public String toString() {
            return String.format("%-22s Current: %3d  Target: %3d  Gap: %3d  Priority: %.2f", skill, current, required,
                    required - current, priority);
        }
    }

    public List<Gap> analyze(StudentProfile profile, Career career) {
        MinHeap<Gap> heap = new MinHeap<>(Comparator.comparingDouble(g -> -g.priority));
        for (Skill s : career.getRequirements()) {
            int current = profile.getLevel(s.getName());
            if (current < s.getRequiredLevel())
                heap.add(new Gap(s.getName(), current, s.getRequiredLevel(), s.getImportance()));
        }
        List<Gap> result = new ArrayList<>();
        while (!heap.isEmpty())
            result.add(heap.remove());
        return result;
    }
}
