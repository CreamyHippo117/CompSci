public class StudentRecord implements Comparable<StudentRecord> {
    private String name;
    private int[] scores;

    public int compareTo(StudentRecord other){
        if (this.getFinalAverage() < other.getFinalAverage()){
            return -1;
        }
        if (this.getFinalAverage() > other.getFinalAverage()){
            return 1;
        }
        if  (this.getFinalAverage() == other.getFinalAverage()) {
            return this.getName().compareTo(other.getName());
        }
        return 0;
    }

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
        if (testNumber >= scores.length || testNumber <= scores.length){
            return -1;
        }
        else {
            return scores[testNumber];
        }
    }
    public double getAverage(int first, int last){
        int sum = last - first;
        int total = 0;
        for (int i = first; i <= last; i++) {
            total += scores[i];
        }
        return (double) total/sum;
    }
    public double getAverage(){  
    if (scores.length == 0){
        return 0.0;
    }
    return getAverage(0, scores.length - 1);
    }
    public boolean hasImproved(){
        for (int i = 0; i < scores.length; i++) {
            if(scores[i] <= scores[i - 1]){
                return false;
            }
        }
        return true;
    }
    public double getFinalAverage(){
        int newcount = scores.length/2;
        if (hasImproved()){
            return getAverage(newcount, scores.length - 1);
        }
        return getAverage();
    }

}
