package com.skillgraph.ml;

import com.skillgraph.model.StudentProfile;
import com.skillgraph.util.CareerCatalog;
import weka.classifiers.trees.J48;
import weka.core.*;

import java.util.*;

public class CareerPredictor {
    private final J48 model;
    private final ArrayList<Attribute> attributes;
    private final Instances header;

    public CareerPredictor() throws Exception {
        attributes = new ArrayList<>();
        for (String skill : CareerCatalog.SKILLS)
            attributes.add(new Attribute(skill));
        List<String> labels = List.of("Data Scientist", "Data Analyst", "ML Engineer", "Software Developer");
        attributes.add(new Attribute("Career", labels));
        header = new Instances("SkillGraphCareerProfiles", attributes, 0);
        header.setClassIndex(header.numAttributes() - 1);
        Instances training = buildTrainingData();
        model = new J48();
        model.setUnpruned(false);
        model.buildClassifier(training);
    }

    private Instances buildTrainingData() {
        Instances data = new Instances(header, 0);
        add(data, 85, 80, 85, 80, 70, 20, 35, 10, "Data Scientist");
        add(data, 90, 65, 90, 85, 60, 15, 30, 10, "Data Scientist");
        add(data, 75, 70, 80, 75, 80, 25, 40, 20, "Data Scientist");
        add(data, 80, 90, 75, 55, 85, 20, 30, 15, "Data Analyst");
        add(data, 65, 85, 65, 35, 90, 20, 25, 25, "Data Analyst");
        add(data, 70, 75, 70, 45, 80, 30, 35, 15, "Data Analyst");
        add(data, 70, 60, 70, 90, 35, 40, 85, 10, "ML Engineer");
        add(data, 75, 45, 65, 85, 30, 65, 90, 20, "ML Engineer");
        add(data, 85, 55, 75, 95, 45, 50, 85, 10, "ML Engineer");
        add(data, 20, 20, 25, 10, 20, 90, 90, 65, "Software Developer");
        add(data, 25, 30, 25, 10, 15, 80, 85, 90, "Software Developer");
        add(data, 35, 40, 35, 20, 25, 85, 80, 85, "Software Developer");
        return data;
    }

    private void add(Instances data, double a, double b, double c, double d, double e, double f, double g, double h,
            String label) {
        double[] values = { a, b, c, d, e, f, g, h, header.classAttribute().indexOfValue(label) };
        data.add(new DenseInstance(1.0, values));
    }

    public String predict(StudentProfile profile) throws Exception {
        double[] values = new double[header.numAttributes()];
        for (int i = 0; i < CareerCatalog.SKILLS.size(); i++)
            values[i] = profile.getLevel(CareerCatalog.SKILLS.get(i));
        values[values.length - 1] = Utils.missingValue();
        Instance instance = new DenseInstance(1.0, values);
        instance.setDataset(header);
        return header.classAttribute().value((int) model.classifyInstance(instance));
    }
}
