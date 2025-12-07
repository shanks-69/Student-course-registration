import java.util.ArrayList;

public class Student {
    private int Studentid;
    private String StudentName;
    private ArrayList <Course> registeredcourses;


public Student(int Studentid,String StudentName){
    this.Studentid = Studentid;
    this.StudentName = StudentName;
    this.registeredcourses = new ArrayList<>();
}

public int getStudentid() {
    return Studentid;
}

public void setStudentid(int studentid) {
    Studentid = studentid;
}

public String getStudentName() {
    return StudentName;
}

public void setStudentName(String studentName) {
    StudentName = studentName;
}
}

