import java.util.ArrayList;

public class Registration {
    private ArrayList<Student> students;
    private ArrayList<Course> courses;

public Registration(){
    this.students = new ArrayList<>();
    this.courses = new ArrayList<>();
}



    public void registerStudent(Student student, Course course) {
        System.out.println(student.getStudentName() + " registered for " + course.getCourseName());
    }


}
