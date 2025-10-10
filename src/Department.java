import java.util.ArrayList;
import java.util.UUID;

public class Department {
    private UUID departmentID;
    private String name;
    private DepartmentHead departmentHead;
    private ArrayList<Professor> professors;

    public Department(String name) {
        this.departmentID = UUID.randomUUID();
        this.name = name;
        this.departmentHead = null;
        this.professors = new ArrayList<Professor>();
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

    // Methods
    public ArrayList<Course> getCourses() {
        ArrayList<Course> courses = new ArrayList<Course>();
        for (Professor professor : professors) {
            courses.addAll(professor.getCourses());
        }
        return courses;
    }

    public void addProfessor(Professor p) {
        if (!professors.contains(p))
            professors.add(p);
    }

    public void removeProfessor(Professor p) {
        if (professors.contains(p))
            professors.remove(p);
    }

    public void addCourse(Course c) {
        if (!getCourses().contains(c)) {
            Professor professor = c.getProfessor();
            professor.addCourse(c);
        }
    }

    public void removeCourse(Course c) {
        if (getCourses().contains(c)) {
            Professor professor = c.getProfessor();
            professor.removeCourse(c);
        }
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