import java.util.ArrayList;
import java.util.UUID;

public class Department {
    private UUID departmentID;
    private String name;
    private DepartmentHead departmentHead;
    private ArrayList<Professor> professors;
    private ArrayList<Course> courses;

    public Department(String name) {
        this.departmentID = UUID.randomUUID();
        this.name = name;
        this.departmentHead = null;
        this.professors = new ArrayList<Professor>();
        this.courses = new ArrayList<Course>();
    }

    // Department ID
    public UUID getDepartmentID() {
        return departmentID;
    }

    // Getter & Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public DepartmentHead getDepartmentHead() {
        return departmentHead;
    }

    public void setDepartmentHead(DepartmentHead departmentHead) {
        this.departmentHead = departmentHead;
    }

    public ArrayList<Professor> getProfessors() {
        return professors;
    }

    public void setProfessors(ArrayList<Professor> professors) {
        this.professors = professors;
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public void setCourses(ArrayList<Course> courses) {
        this.courses = courses;
    }

    // Methods
    public void addProfessor(Professor p) {
        if (!professors.contains(p))
            professors.add(p);

        // ! THROW EXCEPTION: PROFESSOR ALREADY ADDED
    }

    public void removeProfessor(Professor p) {
        if (professors.contains(p))
            professors.remove(p);

        // ! THROW EXCEPTION: PROFESSOR NOT IN THIS DEPARTMENT
    }

    public void addCourse(Course c) {
        if (!courses.contains(c)) {
            courses.add(c);
        }

        // ! THROW EXCEPTION: PROFESSOR ALREADY ADDED
    }

    public void removeCourse(Course c) {
        if (courses.contains(c)) {
            courses.remove(c);
        }
        // ! THROW EXCEPTION: PROFESSOR NOT IN THIS DEPARTMENT
    }

    @Override
    public String toString() {
        return "Department{name=" + name + ", departmentID=" + departmentID + "}";
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof Department) {
            Department otherDepartment = (Department) other;
            if (this.departmentID.equals(otherDepartment.getDepartmentID()))
                return true;
        }

        return false;
    }

    @Override
    public int hashCode() {
        return departmentID.hashCode();
    }
}