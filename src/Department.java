import java.util.ArrayList;

public class Department {
    private String departmentID;
    private String name;
    private ArrayList<String> professors;
    private ArrayList<String> courses;

    public Department(String departmentID, String name) {
        this.departmentID = departmentID;
        this.name = name;
        this.professors = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    public String getDepartmentID() {
        return departmentID;
    }

    public String getName() {
        return name;
    }

    public ArrayList<String> getProfessors() {
        return professors;
    }

    public ArrayList<String> getCourses() {
        return courses;
    }

    public void addProfessor (String professor) {
        professors.add(professor);
        System.out.println("Professor " + name + " added to this department.");
    }

    public void removeProfessor (String professor) {
        if (professors.remove(professor)) {
            System.out.println("Professor " + name + " was removed from this department.");
        }
        else {
            System.out.println("That professor was not found in this department.");
        }
    }

    public void addCourse (String course) {
        courses.add(course);
        System.out.println(course + " was added to this department.");
    }

    public void viewCourses() {
        System.out.println("These are the courses offered by " + name + ":");
        for (String course : courses) {
            System.out.println(course);
        }
    }
}