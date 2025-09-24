// Kaelen is working on this Class

import java.util.ArrayList;

public class Course {
    private String courseName;
    private Professor professor;
    private ArrayList<Student> students;
    private ArrayList<Assignment> assigments;

    Course(String courseName, Professor professor){
        this.courseName = courseName;
        this.professor = professor;
        students = new ArrayList<Student>();
    }

    // Getters & Setters

    public String getCourseName(){
        return courseName;
    }

    public void setCourseName(String courseName){
        this.courseName = courseName;
    }

    public Professor getProfessor(){
        return professor;
    }

    public void setProfessor(Professor professor){
        this.professor = professor;
    }

    public ArrayList<Student> getStudents(){
        return students;
    }

    public void setStudents(ArrayList<Student> students){
        this.students = students;
    }

    // Methods

    public void addStudent(Student student){

    }

    public void removeStudent(Student student){

    }


}
