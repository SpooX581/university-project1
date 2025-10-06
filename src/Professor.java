import java.util.ArrayList;

public class Professor extends Staff {
    private ArrayList<Course> coursesTaught;
    private int profID;
    private String profName;
    private String profDept;

    Professor(String name){
        super(name, 3);
        this.coursesTaught = new ArrayList<Course>();
    }

    // Methods
    public void assignGrade(Student student, Course courseOfStudent, String grade) {
        if (this.coursesTaught.contains(courseOfStudent)) {
            student.addGrade(courseOfStudent, grade);
            System.out.println("Grade assigned: " + grade + " to " + student.getName() + " for course " 
                + courseOfStudent.getCourseName());
        } 
        else {
            System.out.println("This professor does not teach that course.");
        }
    }

    public void addCourse(Course course, Professor professor) {
        if (!coursesTaught.contains(course)) {
            coursesTaught.add(course);
            System.out.println(course.getCourseName() + " has been added to to Professor " + professor.getProfName()
                + "'s list of courses.");
        } 
        else {
            System.out.println("That course already exists in their teaching list.");
        }
    }

    public void removeCourse(Course course, Professor professor) {
        if (coursesTaught.contains(course)) {
            coursesTaught.remove(course);
            System.out.println(course.getCourseName() + " has been removed from Professor " + professor.getProfName()
            + "'s teaching list.");
        } 
        else {
            System.out.println("That course was not found.");
        }
    }

    // Getter & Setter
    public int getProfID() {
        return this.profID;
    }

    public void setProfID(int profID) {
        this.profID = profID;
    }

    public String getProfName() {
        return this.profName;
    }

    public void setProfName(String profName) {
        this.profName = profName;
    }

    public String getProfDept() {
        return this.profDept;
    }

    public void setProfDepartment(String profDept) {
        this.profDept = profDept;
    }

    public ArrayList<Course> getCourses(){
        return this.coursesTaught;
    }

    public void setCourses(ArrayList<Course> courses){
        this.coursesTaught = courses;
    }
}