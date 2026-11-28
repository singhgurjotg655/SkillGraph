package com.skillgraph.gui;

import com.skillgraph.model.*;
import com.skillgraph.engine.*;
import com.skillgraph.ml.CareerPredictor;
import com.skillgraph.util.CareerCatalog;
import com.skillgraph.datastructures.CustomStack;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.*;

public class Dashboard extends JFrame {
    private final CareerCatalog catalog = new CareerCatalog();
    private final StudentProfile profile = new StudentProfile();
    private final Map<String, JSlider> sliders = new LinkedHashMap<>();
    private final CustomStack<Map<String, Integer>> undo = new CustomStack<>();
    private CareerPredictor predictor;
    private final JComboBox<String> careerBox = new JComboBox<>(catalog.getCareers().keySet().toArray(new String[0]));
    private final JTextArea output = new JTextArea();
    private final JLabel prediction = new JLabel("Predicted career: —");

    public Dashboard() {
        super("SkillGraph | Intelligent Skill Gap & Career Path Analyzer");
        try {
            predictor = new CareerPredictor();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Could not initialize Weka model: " + ex.getMessage());
        }
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1050, 720);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(241, 245, 249));
        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(new EmptyBorder(16, 16, 16, 16));
        root.setBackground(new Color(241, 245, 249));
        setContentPane(root);
        JLabel title = new JLabel("SkillGraph");
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(new Color(15, 23, 42));
        JLabel subtitle = new JLabel("Understand your skill gaps. Plan your next career move.");
        subtitle.setForeground(new Color(71, 85, 105));
        JPanel heading = new JPanel(new GridLayout(2, 1));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(subtitle);
        root.add(heading, BorderLayout.NORTH);

        JPanel left = new JPanel(new BorderLayout(8, 8));
        left.setBackground(Color.WHITE);
        left.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(203, 213, 225)),
                new EmptyBorder(12, 12, 12, 12)));
        JLabel profileTitle = new JLabel("Your skill profile (0–100)");
        profileTitle.setFont(new Font("SansSerif", Font.BOLD, 16));
        left.add(profileTitle, BorderLayout.NORTH);
        JPanel fields = new JPanel(new GridLayout(CareerCatalog.SKILLS.size(), 1, 4, 4));
        fields.setOpaque(false);
        for (String skill : CareerCatalog.SKILLS) {
            JSlider slider = new JSlider(0, 100, 0);
            slider.setMajorTickSpacing(50);
            slider.setPaintTicks(true);
            slider.setPaintLabels(true);
            JPanel row = new JPanel(new BorderLayout());
            row.setOpaque(false);
            JLabel label = new JLabel(skill);
            label.setPreferredSize(new Dimension(145, 25));
            row.add(label, BorderLayout.WEST);
            row.add(slider, BorderLayout.CENTER);
            fields.add(row);
            sliders.put(skill, slider);
        }
        left.add(fields, BorderLayout.CENTER);
        JPanel controls = new JPanel(new GridLayout(0, 1, 6, 6));
        controls.setOpaque(false);
        JButton demo = new JButton("Load demo profile");
        demo.addActionListener(e -> loadDemo());
        JButton undoButton = new JButton("Undo profile change");
        undoButton.addActionListener(e -> undoProfile());
        JButton analyze = new JButton("Analyze selected career");
        analyze.addActionListener(e -> analyze());
        JButton predict = new JButton("Predict career (ML)");
        predict.addActionListener(e -> predict());
        controls.add(new JLabel("Target career:"));
        controls.add(careerBox);
        controls.add(demo);
        controls.add(undoButton);
        controls.add(analyze);
        controls.add(predict);
        left.add(controls, BorderLayout.SOUTH);

        JPanel right = new JPanel(new BorderLayout(8, 8));
        right.setOpaque(false);
        prediction.setFont(new Font("SansSerif", Font.BOLD, 18));
        prediction.setForeground(new Color(22, 101, 52));
        right.add(prediction, BorderLayout.NORTH);
        output.setEditable(false);
        output.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        output.setLineWrap(false);
        JScrollPane scroll = new JScrollPane(output);
        scroll.setBorder(BorderFactory.createTitledBorder("Analysis results"));
        right.add(scroll, BorderLayout.CENTER);
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Analysis", right);
        tabs.addTab("Skill dependency graph", new GraphPanel(catalog.getGraph()));
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, tabs);
        split.setResizeWeight(.48);
        root.add(split, BorderLayout.CENTER);
        output.setText(
                "Load the demo profile or enter your proficiency levels, then choose an action.\n\nNote: ML output is a classroom demonstration based on a small synthetic dataset.");
    }

    private void saveUndo() {
        undo.push(profile.asMap());
    }

    private void loadDemo() {
        saveUndo();
        int[] values = { 85, 75, 55, 40, 70, 30, 45, 20 };
        for (int i = 0; i < values.length; i++)
            sliders.get(CareerCatalog.SKILLS.get(i)).setValue(values[i]);
        syncProfile();
        output.setText("Demo profile loaded. Select a target career and click Analyze.");
    }

    private void syncProfile() {
        for (String s : CareerCatalog.SKILLS)
            profile.setLevel(s, sliders.get(s).getValue());
    }

    private void undoProfile() {
        if (undo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No previous profile to restore.");
            return;
        }
        Map<String, Integer> old = undo.pop();
        for (String s : CareerCatalog.SKILLS)
            sliders.get(s).setValue(old.getOrDefault(s, 0));
        syncProfile();
        output.setText("Previous profile restored.");
    }

    private void analyze() {
        syncProfile();
        Career career = catalog.getCareer((String) careerBox.getSelectedItem());
        var gaps = new SkillGapAnalyzer().analyze(profile, career);
        var path = new LearningPathGenerator().generate(profile, career, catalog.getGraph());
        StringBuilder sb = new StringBuilder("TARGET CAREER: ").append(career.getName())
                .append("\n\nSKILL GAPS (ranked by importance × gap)\n");
        if (gaps.isEmpty())
            sb.append("No gaps found against this sample career profile.\n");
        else
            for (var g : gaps)
                sb.append(g).append("\n");
        sb.append("\nSUGGESTED LEARNING ORDER\n");
        if (path.isEmpty())
            sb.append("No learning tasks suggested.\n");
        else
            for (int i = 0; i < path.size(); i++)
                sb.append(i + 1).append(". ").append(path.get(i)).append("\n");
        sb.append("\nThe target requirements are illustrative project data, not official job standards.");
        output.setText(sb.toString());
        prediction.setText("Target career: " + career.getName());
    }

    private void predict() {
        syncProfile();
        if (predictor == null) {
            JOptionPane.showMessageDialog(this, "ML model is unavailable.");
            return;
        }
        try {
            String result = predictor.predict(profile);
            prediction.setText("ML career prediction: " + result);
            output.setText("Weka J48 Decision Tree prediction\n\nPredicted category: " + result
                    + "\n\nThis is a demonstration prediction from a small synthetic training set. It should not be interpreted as a validated career assessment.\n\nUse Analyze selected career to inspect skill gaps for a specific target role.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Prediction failed: " + ex.getMessage());
        }
    }
}
