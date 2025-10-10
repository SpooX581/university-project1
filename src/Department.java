import java.util.ArrayList;
import java.util.UUID;

public class Department {
    private UUID departmentID;
    private String name;
    private ArrayList<Professor> professors;
    private DepartmentHead departmentHead;

    public Department(String name) {
        this.departmentID = UUID.randomUUID();
        this.name = name;
        this.professors = new ArrayList<Professor>();
        this.departmentHead = null;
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

    public int getNumberOfProfessors() {
        return professors.size();
    }

    // Methods
    public ArrayList<Professor> getProfessors() {
        return professors;
    }

    public ArrayList<Course> getCourses() {
        ArrayList<Course> allDepartmentCourses = new ArrayList<Course>();
        for (Professor p : professors) {
            for (Course c : p.getCourses()) {
                allDepartmentCourses.add(c);
            }
        }

        return allDepartmentCourses;
    }

    public void addProfessor(Professor professor) {
        if (!professors.contains(professor))
            professors.add(professor);

        // THROW EXCEPTION: PROFESSOR ALREADY ADDED
    }

    public void removeProfessor(Professor professor) {
        if (professors.contains(professor))
            professors.remove(professor);

        // THROW EXCEPTION: PROFESSOR NOT IN THIS DEPARTMENT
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