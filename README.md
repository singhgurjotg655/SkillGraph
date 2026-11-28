# SkillGraph – Intelligent Skill Gap & Career Path Analyzer

Java 17 + Swing + Weka (J48 Decision Tree). This is a classroom-project prototype using a small illustrative synthetic training dataset. Its career predictions are educational suggestions, not hiring or employability assessments.

## Run
1. Install JDK 17+ and Maven.
2. Open this folder in IntelliJ IDEA as a Maven project, or use a terminal here:
   `mvn clean compile`
   `mvn exec:java`
3. Maven downloads Weka and its dependencies on the first build.

## How to use
- Enter proficiency scores from 0 to 100 for the listed skills.
- Select a target career to see its gaps and a prerequisite-aware learning sequence.
- Click **Predict career** to get the Weka J48 model's predicted category.
- Use **Load demo profile** to populate sample values.

## Data structures demonstrated
- Custom hash table: skill profile lookup.
- Custom graph + BFS/DFS: prerequisite relationships and learning sequence.
- Custom binary min-heap: priority ranking of missing skills.
- Custom BST: order skills by proficiency for a sorted report.\n- Custom linked stack: undo profile changes.
- Custom queue: task/request processing demonstration.
- Java HashSet: completed skills and visited-node tracking.

## Dataset and limitations
`data/career_training.csv` documents a small illustrative labelled dataset. The model is trained in memory from a generated set of synthetic examples so the project runs without external datasets. Replace/expand the examples with ethically collected, representative data before making any real-world claims. Report model accuracy only after a held-out evaluation; the current application does not claim validated career prediction accuracy.

## Project structure
- `model`: Skill, Career, StudentProfile
- `datastructures`: custom hash table, graph, heap, stack, queue
- `engine`: gap analysis and learning path generation
- `ml`: Weka classifier
- `gui`: Swing dashboard and graph panel
- `util`: sample career catalog

## Viva points
The graph models prerequisite relationships (directed edges). BFS explores prerequisite levels. The priority heap ranks gaps using a transparent score based on importance and proficiency gap. Weka J48 predicts one of the configured career labels from proficiency features. The rule-based gap analysis and ML career prediction are separate functions.
