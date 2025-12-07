public class Course {
    private int CourseId;
    private String CourseName;
    private int Coursecapacity;
    


public Course(int CourseId,String CourseName,int Coursecapacity){
    this.CourseId = CourseId;
    this.CourseName = CourseName;
    
}

public int getCourseId() {
    return CourseId;
}

public void setCourseId(int courseId) {
    CourseId = courseId;
}

public String getCourseName() {
    return CourseName;
}

public void setCourseName(String courseName) {
    CourseName = courseName;
}

public int getCoursecapacity() {
    return Coursecapacity;
}

public void setCoursecapacity(int coursecapacity) {
    Coursecapacity = coursecapacity;
}
}


