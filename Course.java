
public class Course {
    private String courseName;
    private StudentRecord[] enrolledStudents;

    public Course(String courseName, StudentRecord[] enrolledStudents) {
        this.courseName = courseName;
        this.enrolledStudents = enrolledStudents;
    }
 
    public Course(String courseName) {
        this(courseName, new StudentRecord[0]);
    }
    public Course(String courseName, int maxEnrollment){
        this(courseName, new StudentRecord[maxEnrollment]);
    }
    public String getCourseName() {
        return courseName;
    }

    public StudentRecord[] getEnrolledStudents() {
        return enrolledStudents;
    }

  public String toString() {
    String result = "== " + courseName + " ==\n";
    for (int i = 0; i < enrolledStudents.length; i++) {
        if (enrolledStudents[i] != null) {
            result += (i + 1) + ".) " + enrolledStudents[i].toString() + "\n";
        }
    }
    return result;
}

    public String findBestStudent() {
        StudentRecord best = enrolledStudents[0];
        for (int i = 1; i < enrolledStudents.length; i++) {
            if (best == null || enrolledStudents[i].getFinalAverage() > best.getFinalAverage()) {
                best = enrolledStudents[i];
            }
        }
        return best.getName();
    }

    public double calculateTestAverage(int testNumber) {
        double sum = 0;
        for (int i = 0; i < enrolledStudents.length; i++) {
            sum += enrolledStudents[i].getTestScore(testNumber);
        }
        return sum / enrolledStudents.length;
    }

    public void addStudent(StudentRecord newStudent) {
        if (newStudent == null) {
            return;
        }

        StudentRecord[] newArray = new StudentRecord[enrolledStudents.length + 1];

        for (int i = 0; i < enrolledStudents.length; i++) {
            newArray[i] = enrolledStudents[i];
        }

        newArray[newArray.length - 1] = newStudent;
        enrolledStudents = newArray;
    }

    public void addStudent(String name, int[] scores) {
        addStudent(new StudentRecord(name, scores));
    }
    public boolean isRanked(){
        int lastopen = -1;
        for (int i = 0; i < enrolledStudents.length; i++) {
        if (enrolledStudents[i] != null){
         if (enrolledStudents[lastopen] != null &&
             enrolledStudents[lastopen].compareTo(enrolledStudents[i]) > 0) {
            return false;
        }
        lastopen = i;
    }
        }
        return true;
        }

        public void enrollStudent(StudentRecord student){
            for (int i = 0; i < enrolledStudents.length; i++) {
                if (enrolledStudents[i] == null) {
                    enrolledStudents[i] = student;
                    return;
                }
            }
        }
        public boolean dropStudent(StudentRecord student){
            for (int i = 0; i < enrolledStudents.length; i++) {
                if (enrolledStudents[i] != null) {
                    if (enrolledStudents[i] == student)
                        enrolledStudents[i] = null;
                        return true;   
                    }
                }
                return false;
            }
            public int countEnrolledStudents(){
                int count = 0;
                for (int i = 0; i < enrolledStudents.length; i++) {
                    if (enrolledStudents[i] != null) {
                        count++;
                    }
                }
                return count;
            }
            public void increaseClassSizeBy(int sizeIncrease){
                StudentRecord[] added = new StudentRecord[enrolledStudents.length + sizeIncrease];
                for (int i = 0; i < added.length; i++) {
                    if (i < enrolledStudents.length) {
                        added[i] = enrolledStudents[i];
                    }
                    else {
                        added[i] = null;
                    }
                }
                enrolledStudents = added;
            }
        }
    

