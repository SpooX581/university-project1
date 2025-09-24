// Kaelen is working on this Class

import java.util.ArrayList;

public class Student {
    private String name;
    private int studentID;
    private ArrayList<Course> courses;
    private double gpa;

    Student(String name, int studentID){
        this.name = name;
        this.studentID = studentID;
        courses = new ArrayList<Course>();
        this.gpa = 0.0;
    }

    // Getters & Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStudentID(){
        return studentID;
    }

    public void setStudentID(int studentID){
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

    public void enrollCourse(Course course){
        courses.add(course);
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

    public void submitAssignment(){
        
    }

    


    @Override
    public String toString() {
        return "Name: " + name + "\nStudentID: " + studentID + "\nCourses: " + courses + "\nGPA: " + gpa;
    }

    public static void main(String[] args) {
        Student student = new Student("Kaelen", 1230);
        System.out.println(student.toString());
    }

}
