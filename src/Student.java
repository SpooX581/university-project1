import java.util.ArrayList;
import java.util.HashMap;

public class Student {
    private String name;
    private String studentID;
    private ArrayList<Course> courses;
    private HashMap<Course, String> grades;
    private double gpa;

    public Student(String name, String studentID){
        this.name = name;
        this.studentID = studentID;
        this.grades = new HashMap<>();
        this.courses = new ArrayList<>();
        this.gpa = 0.0;
    }

    // Using a HashMap is generally better for storing students' grades 
    // because it allows you to associate each student's name (or ID) with their grade
    public void addGrade(Course course, String grade) {
        grades.put(course, grade);
    }

    public String getGrade(Course course) {
        return grades.get(course);
    }

    // Getters & Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStudentID(){
        return studentID;
    }

    public void setStudentID(String studentID){
        this.studentID = studentID;
    }

    public ArrayList<Course> getCourses(){
        return courses;
    }

    public void setCourses(ArrayList<Course> courses){
        this.courses = courses;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    // Methods

    public void enrollCourse(Course courseName){
        courses.add(courseName);
    }

    public void dropCourse(Course course){
        courses.remove(course);
    }

    public void calculateGPA(){
        double newGPA = 0.0;

        for (Course course : courses){
            // come back when courses is done
        }

        setGpa(newGPA);
    }

    @Override
    public String toString() {
        return "Name: " + name + 
        "\nStudentID: " + studentID + 
        "\nCourses: " + courses + 
        "\nGPA: " + gpa;
    }
}
