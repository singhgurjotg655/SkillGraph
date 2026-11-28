package com.skillgraph.util;

import com.skillgraph.model.Career;
import com.skillgraph.datastructures.SkillGraph;
import java.util.*;

public class CareerCatalog {
    public static final List<String> SKILLS=List.of("Python","SQL","Statistics","Machine Learning","Data Visualization","Java","Algorithms","Web Development");
    private final Map<String,Career> careers=new LinkedHashMap<>();
    private final SkillGraph graph=new SkillGraph();

    public CareerCatalog(){
        for(String s:SKILLS)graph.addSkill(s);
        graph.addDependency("Python","Statistics");
        graph.addDependency("Statistics","Machine Learning");
        graph.addDependency("Python","Machine Learning");
        graph.addDependency("SQL","Data Visualization");
        graph.addDependency("Java","Algorithms");
        graph.addDependency("Algorithms","Machine Learning");
        graph.addDependency("Java","Web Development");

        Career ds=new Career("Data Scientist");
        ds.addRequirement("Python",80,5);ds.addRequirement("SQL",65,3);ds.addRequirement("Statistics",80,5);ds.addRequirement("Machine Learning",75,5);ds.addRequirement("Data Visualization",60,3);
        careers.put(ds.getName(),ds);
        Career da=new Career("Data Analyst");
        da.addRequirement("Python",65,3);da.addRequirement("SQL",80,5);da.addRequirement("Statistics",65,4);da.addRequirement("Data Visualization",85,5);
        careers.put(da.getName(),da);
        Career ml=new Career("ML Engineer");
        ml.addRequirement("Python",75,4);ml.addRequirement("Statistics",70,3);ml.addRequirement("Machine Learning",90,5);ml.addRequirement("Java",50,2);ml.addRequirement("Algorithms",80,4);
        careers.put(ml.getName(),ml);
        Career se=new Career("Software Developer");
        se.addRequirement("Java",85,5);se.addRequirement("Algorithms",85,5);se.addRequirement("SQL",45,2);se.addRequirement("Web Development",75,4);
        careers.put(se.getName(),se);
    }
    public Map<String,Career> getCareers(){return Collections.unmodifiableMap(careers);}
    public Career getCareer(String name){return careers.get(name);}
    public SkillGraph getGraph(){return graph;}
}
