import java.util.ArrayList;
import java.util.UUID;

public class Department {
    private UUID departmentID;
    private University university;
    private String name;
    private DepartmentHead departmentHead;
    private ArrayList<Professor> professors;
    private Professor substituteProfessor;
    private ArrayList<Course> courses;

    public Department(String name, University university) {
        this.departmentID = UUID.randomUUID();
        this.name = name;
        this.university = university;
        this.departmentHead = null;
        this.professors = new ArrayList<Professor>();
        this.courses = new ArrayList<Course>(); 

        // Create a Substitute Professor
        this.substituteProfessor = new Professor("Substitute Professor", this, UUID.randomUUID().toString(), true);
    }

    public Department(String name) {
        this.name = name;
        this.departmentID = UUID.randomUUID();
    }

    // Getter & Setters
    public UUID getDepartmentID() {
        return departmentID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public University getUniversity() {
        return university;
    }

    public Professor getSubstituteProfessor() {
        return substituteProfessor;
    }

    public void setSubstituteProfessor(Professor substituteProfessor) {
        this.substituteProfessor = substituteProfessor;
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

    public void addProfessor(Professor p) {
        if (!professors.contains(p) && !p.isSubstitute())
            professors.add(p);
    }

    public void removeProfessor(Professor p) {
        if (professors.contains(p) && !p.isSubstitute())
            professors.remove(p);
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course c) {
        if (!courses.contains(c))
            courses.add(c);
    }

    public void removeCourse(Course c) {
        if (courses.contains(c))
            courses.remove(c);
    }

    public ArrayList<Course> getCoursesWithoutProfessor() {
        ArrayList<Course> coursesWithoutProfessor = new ArrayList<Course>();
        for (Course c : courses) {
            if (c.getProfessor() == null || c.getProfessor().isSubstitute())
                coursesWithoutProfessor.add(c);
        }

        return coursesWithoutProfessor;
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