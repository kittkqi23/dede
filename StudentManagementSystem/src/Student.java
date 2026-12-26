import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    String id;
    String name;
    Map<String, Integer> subjectMarks = new LinkedHashMap<>();

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getTotalMarks() {
        return subjectMarks.values().stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    public double getAverageMarks() {
        return subjectMarks.values().stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
    }

    @Override
    public String toString() {
        String subjectsInline = subjectMarks.isEmpty()
                ? "(none)"
                : subjectMarks.entrySet().stream()
                .map(e -> e.getKey() + ": " + e.getValue())
                .collect(Collectors.joining(", "));

        return "Student ID: " + id + "\n"
                + "Name: " + name + "\n"
                + "Subjects:  " + subjectsInline + "\n"
                + "Total Marks: " + getTotalMarks() + "\n"
                + "\nAverage: " + String.format("%.2f", getAverageMarks());
    }
}