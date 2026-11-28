package com.skillgraph.gui;

import com.skillgraph.datastructures.SkillGraph;
import javax.swing.*;
import java.awt.*;
import java.util.*;

public class GraphPanel extends JPanel {
    private final SkillGraph graph;

    public GraphPanel(SkillGraph graph) {
        this.graph = graph;
        setPreferredSize(new Dimension(700, 330));
        setBackground(new Color(248, 250, 252));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Map<String, Point> p = new LinkedHashMap<>();
        p.put("Python", new Point(100, 80));
        p.put("Java", new Point(100, 240));
        p.put("SQL", new Point(300, 80));
        p.put("Statistics", new Point(300, 160));
        p.put("Algorithms", new Point(300, 260));
        p.put("Data Visualization", new Point(510, 60));
        p.put("Machine Learning", new Point(510, 180));
        p.put("Web Development", new Point(510, 280));
        g2.setStroke(new BasicStroke(2));
        g2.setColor(new Color(148, 163, 184));
        graph.getEdges().forEach((from, tos) -> {
            for (String to : tos) {
                Point a = p.get(from), b = p.get(to);
                if (a != null && b != null) {
                    g2.drawLine(a.x + 55, a.y + 16, b.x - 55, b.y + 16);
                }
            }
        });
        for (var e : p.entrySet()) {
            Point pt = e.getValue();
            g2.setColor(new Color(219, 234, 254));
            g2.fillRoundRect(pt.x - 55, pt.y, 110, 34, 14, 14);
            g2.setColor(new Color(30, 64, 175));
            g2.drawRoundRect(pt.x - 55, pt.y, 110, 34, 14, 14);
            g2.setFont(new Font("SansSerif", Font.BOLD, 11));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(e.getKey(), pt.x - fm.stringWidth(e.getKey()) / 2, pt.y + 22);
        }
        g2.dispose();
    }
}
