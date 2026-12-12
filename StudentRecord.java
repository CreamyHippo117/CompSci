
public class StudentRecord implements Comparable<StudentRecord> {
    private String name;
    private int[] scores;

    public int compareTo(StudentRecord other) {
        if (this.getFinalAverage() > other.getFinalAverage()) {
            return -1;
        }
        if (this.getFinalAverage() < other.getFinalAverage()) {
            return 1;
        }
        return this.getName().compareTo(other.getName());
    }

    public StudentRecord(String name, int[] scores) {
        this.name = name;
        if (scores == null) {
            this.scores = new int[0];
        } else {
            this.scores = scores;
        }
    }

    public StudentRecord(String name) {
        this(name, null);
    }

    public String getName() {
        return name;
    }

    public int[] getScores() {
        return scores;
    }

    public int getTestScore(int testNumber) {
        if (testNumber >= scores.length || testNumber < 0) {
            return -1;
        }
        return scores[testNumber];
    }

    public String toString() {
        String result = name + "'s scores: [";
        for (int i = 0; i < scores.length; i++) {
            result += scores[i];
            if (i < scores.length - 1) {
                result += ", ";
            }
        }
        return result + "]";
    }

    public double getAverage(int first, int last) {
        int count = last - first + 1;
        int total = 0;
        for (int i = first; i <= last; i++) {
            total += scores[i];
        }
        return (double) total / count;
    }

    public double getAverage() {
        if (scores.length == 0) {
            return 0.0;
        }
        return getAverage(0, scores.length - 1);
    }

    public boolean hasImproved() {
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] < scores[i - 1]) {
                return false;
            }
        }
        return true;
    }

    public double getFinalAverage() {
        if (scores.length == 0) {
            return 0.0;
        }
        int newcount = scores.length / 2;
        if (hasImproved()) {
            return getAverage(newcount, scores.length - 1);
        }
        return getAverage();
    }

    public boolean equals(StudentRecord other){
        if (other == null){
            return false;
        }
        if (!this.name.equals(other.name)) {
            return false;
        }
        if (this.scores.length != other.scores.length) {
            return false;
        }
         for (int i = 0; i < scores.length; i++) {
        if (this.scores[i] != other.scores[i]) {
            return false;
        }
    }
    return true;

    }
}

