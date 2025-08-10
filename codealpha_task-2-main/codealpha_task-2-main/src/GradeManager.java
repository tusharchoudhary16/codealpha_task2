import java.util.ArrayList;

public class GradeManager {
    private ArrayList<Student> studentList;

    public GradeManager() {
        studentList = new ArrayList<>();
    }

    public void addStudent(Student s) {
        studentList.add(s);
    }

    public String getReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("STUDENT GRADE REPORT\n\n");
        sb.append(String.format("%-10s %-10s %-20s %-7s %-7s %-7s\n",
                "Name", "ID", "Scores", "Avg", "High", "Low"));

        for (Student s : studentList) {
            sb.append(String.format("%-10s %-10s %-20s %-7.2f %-7d %-7d\n",
                    s.getName(), s.getId(), s.getScores().toString(),
                    s.getAverage(), s.getHighest(), s.getLowest()));
        }

        return sb.toString();
    }
}

