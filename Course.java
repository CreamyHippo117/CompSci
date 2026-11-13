public class Course {
    private String courseName;
    private StudentRecord[] enrolledStudents;

    public Course(String courseName, StudentRecord[] enrolledStudents){
        this.courseName = courseName;
        this.enrolledStudents = enrolledStudents;
    }
    public Course(String courseName){
        
    }
}
