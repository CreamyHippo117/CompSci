public class StudentRecord {
    private String name;
    private int[] scores;

    public StudentRecord(String name, int[] scores){
        this.name = name;
        if (scores == null){
            this.scores = new int[0];
        }
        else {
            this.scores = scores;
        }
    }
    public StudentRecord(String name){
        this(name, null);
    }
    public String getName(){
        return name;
    }
    public int[] getScores(){
        return scores;
    }
    public int getTestScore(int testNumber){
        if (testNumber >= scores.length){
            return -1;
        }
        else {
            return scores[testNumber];
        }
    }
    public double getAverage(int first, int last){
        int sum = last - first;
        int total = 0;
        for (int i = first - 1; i < sum; i++) {
            total += scores[i];
        }
        return total/sum;
    }
    public double getAverage(){
        getAverage()
    }

}
