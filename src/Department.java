import java.util.ArrayList;

public class Department {
    private String departmentID;
    private String name;
    private ArrayList<Professor> professors;
    private ArrayList<Course> courses;

    public Department(String departmentID, String name) {
        this.departmentID = departmentID;
        this.name = name;
        this.professors = new ArrayList<Professor>();
        this.courses = new ArrayList<>();
    }

    public String getDepartmentID() {
        return departmentID;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Professor> getProfessors() {
        return professors;
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public void addProfessor (Professor professor) {
        professors.add(professor);
        System.out.println("Professor " + name + " added to this department.");
    }

    public void removeProfessor (Professor professor) {
        if (professors.remove(professor)) {
            System.out.println("Professor " + name + " was removed from this department.");
        }
        else {
            System.out.println("That professor was not found in this department.");
        }
    }

    public void addCourse (Course course) {
        courses.add(course);
        System.out.println(course + " was added to this department.");
    }

    public void viewCourses() {
        System.out.println("These are the courses offered by " + name + ":");
        for (Course course : courses) {
            System.out.println(course);
        }
    }
}