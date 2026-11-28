package com.skillgraph.engine;

import com.skillgraph.model.*;
import com.skillgraph.datastructures.SkillGraph;
import java.util.*;

public class LearningPathGenerator {
    public List<String> generate(StudentProfile profile, Career career, SkillGraph graph) {
        List<SkillGapAnalyzer.Gap> gaps = new SkillGapAnalyzer().analyze(profile, career);
        Set<String> needed = new LinkedHashSet<>();
        for (var g : gaps)
            needed.add(g.skill);
        // Include prerequisites that are below a basic readiness threshold.
        Set<String> expanded = new LinkedHashSet<>(needed);
        boolean changed = true;
        while (changed) {
            changed = false;
            for (var entry : graph.getEdges().entrySet())
                for (String dependent : entry.getValue()) {
                    if (expanded.contains(dependent) && profile.getLevel(entry.getKey()) < 60
                            && expanded.add(entry.getKey()))
                        changed = true;
                }
        }
        // Topological-like ordering: repeatedly emit skills whose prerequisites are
        // ready.
        List<String> result = new ArrayList<>();
        Set<String> done = new HashSet<>();
        for (String s : profile.getSkills())
            if (profile.getLevel(s) >= 60)
                done.add(s);
        Map<String, Set<String>> edges = graph.getEdges();
        while (done.size() < done.size() + expanded.size()) {
            boolean progressed = false;
            for (String candidate : expanded) {
                if (done.contains(candidate) || result.contains(candidate))
                    continue;
                boolean ready = true;
                for (var e : edges.entrySet())
                    if (e.getValue().contains(candidate)) {
                        String pre = e.getKey();
                        if (expanded.contains(pre) && !done.contains(pre) && !result.contains(pre)) {
                            ready = false;
                            break;
                        }
                        if (!expanded.contains(pre) && profile.getLevel(pre) < 40) {
                            ready = false;
                            break;
                        }
                    }
                if (ready) {
                    result.add(candidate);
                    progressed = true;
                }
            }
            if (!progressed)
                break;
        }
        // Any remaining skills (e.g. independent nodes) are appended by priority.
        for (String s : expanded)
            if (!result.contains(s))
                result.add(s);
        return result;
    }
}
