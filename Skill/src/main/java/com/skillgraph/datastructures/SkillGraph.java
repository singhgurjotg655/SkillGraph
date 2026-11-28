package com.skillgraph.datastructures;

import java.util.*;

public class SkillGraph {
    private final Map<String, Set<String>> edges = new LinkedHashMap<>();

    public void addSkill(String skill) {
        edges.computeIfAbsent(skill, k -> new LinkedHashSet<>());
    }

    // prerequisite -> dependent skill
    public void addDependency(String prerequisite, String dependent) {
        addSkill(prerequisite);
        addSkill(dependent);
        edges.get(prerequisite).add(dependent);
    }

    public List<String> breadthFirst(String start) {
        List<String> order = new ArrayList<>();
        if (!edges.containsKey(start))
            return order;
        Set<String> visited = new HashSet<>();
        CustomQueue<String> q = new CustomQueue<>();
        q.enqueue(start);
        visited.add(start);
        while (!q.isEmpty()) {
            String cur = q.dequeue();
            order.add(cur);
            for (String next : edges.get(cur))
                if (visited.add(next))
                    q.enqueue(next);
        }
        return order;
    }

    public List<String> depthFirst(String start) {
        List<String> out = new ArrayList<>();
        dfs(start, new HashSet<>(), out);
        return out;
    }

    private void dfs(String node, Set<String> seen, List<String> out) {
        if (!edges.containsKey(node) || !seen.add(node))
            return;
        out.add(node);
        for (String n : edges.get(node))
            dfs(n, seen, out);
    }

    public Map<String, Set<String>> getEdges() {
        Map<String, Set<String>> copy = new LinkedHashMap<>();
        edges.forEach((k, v) -> copy.put(k, new LinkedHashSet<>(v)));
        return copy;
    }
}
