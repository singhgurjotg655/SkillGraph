package com.skillgraph.datastructures;

/**
 * Binary search tree keyed by proficiency score; duplicate scores are stored
 * in-order to the right.
 */
public class SkillBST {
    private static class Node {
        int score;
        String skill;
        Node left, right;

        Node(int score, String skill) {
            this.score = score;
            this.skill = skill;
        }
    }

    private Node root;

    public void insert(int score, String skill) {
        root = insert(root, score, skill);
    }

    private Node insert(Node n, int score, String skill) {
        if (n == null)
            return new Node(score, skill);
        if (score < n.score)
            n.left = insert(n.left, score, skill);
        else
            n.right = insert(n.right, score, skill);
        return n;
    }

    public String ascendingReport() {
        StringBuilder sb = new StringBuilder();
        inorder(root, sb);
        return sb.toString();
    }

    private void inorder(Node n, StringBuilder sb) {
        if (n == null)
            return;
        inorder(n.left, sb);
        sb.append(n.skill).append(": ").append(n.score).append("%\\n");
        inorder(n.right, sb);
    }
}
