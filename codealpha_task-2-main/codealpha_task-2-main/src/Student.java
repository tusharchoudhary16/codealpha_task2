import java.util.ArrayList;

public class Student {
    private String name;
    private String id;
    private ArrayList<Integer> scores;

    public Student(String name, String id) {
        this.name = name;
        this.id = id;
        this.scores = new ArrayList<>();
    }

    public void addScore(int score) {
        scores.add(score);
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public ArrayList<Integer> getScores() {
        return scores;
    }

    public double getAverage() {
        if (scores.isEmpty()) return 0;
        int sum = 0;
        for (int score : scores) sum += score;
        return (double) sum / scores.size();
    }

    public int getHighest() {
        if (scores.isEmpty()) return 0;
        int max = scores.get(0);
        for (int score : scores) {
            if (score > max) max = score;
        }
        return max;
    }

    public int getLowest() {
        if (scores.isEmpty()) return 0;
        int min = scores.get(0);
        for (int score : scores) {
            if (score < min) min = score;
        }
        return min;
    }
}
