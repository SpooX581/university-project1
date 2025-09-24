import java.util.ArrayList;

public class Course {
    private String courseName;
    private Professor professor;
    private ArrayList<Student> students;
    private ArrayList<Assignment> assignments;

    Course(String courseName, Professor professor){
        this.courseName = courseName;
        this.professor = professor;
        students = new ArrayList<Student>();
        assignments = new ArrayList<Assignment>();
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

    public ArrayList<Assignment> getAssignments(){
        return assignments;
    }

    public void setAssignments(ArrayList<Assignment> assignments){
        this.assignments = assignments;
    }


    // Methods

    public void addStudent(Student student){

    }

    public void removeStudent(Student student){

    }

    @Override
    public String toString() {
        return "Course Name: " + courseName + 
        "\nProfessor: " + professor.getName() + 
        "\nStudents: " + students + 
        "\nAssignments: " + assignments;
    }

    public static void main(String[] args) {
        Professor professor = new Professor("Telvin Zhong");
        Course course = new Course("CS 151", professor);



        System.out.println(course.toString());
    }
}
