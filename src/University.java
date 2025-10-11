import java.util.*;

public class University {
    private String name;
    private List<Department> departments;
    private String location;
    private double rating;
    private President president;

    public University(String name, String location, double rating) {
        this.name = name;
        this.location = location;
        this.rating = rating;
        this.departments = new ArrayList<>();
        this.president = null;
    }

    // Name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Location
    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    // Rating
    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    // Departments
    public List<Department> getDepartments() {
        return departments;
    }

    public void addDepartment(Department department) {
        if (!departments.contains(department))
            departments.add(department);
    }

    // Check staff ID
    public Staff checkStaffID(String staffID, int role) {
        if (role == 1) {
            for (Professor professor : getProfessors()) {
                if (professor.getStaffID().equals(staffID)) {
                    return professor;
                }
            }
        } else if (role == 2) {
            for (DepartmentHead departmentHead : getDepartmentHeads()) {
                if (departmentHead.getStaffID().equals(staffID)) {
                    return departmentHead;
                }
            }
        } else if (role == 3) {
            if (president.getStaffID().equals(staffID)) {
                return president;
            }
        }

        return null;
    }

    // President
    public President getPresident() {
        return president;
    }

    public void setPresident(President president) {
        this.president = president;
    }

    // Professors
    public List<Professor> getProfessors() {
        ArrayList<Professor> professors = new ArrayList<Professor>();
        for (Department department : departments) {
            professors.addAll(department.getProfessors());
        }

        return professors;
    }

    // Department Heads
    public List<DepartmentHead> getDepartmentHeads() {
        ArrayList<DepartmentHead> departmentHeads = new ArrayList<DepartmentHead>();
        for (Department department : departments) {
            departmentHeads.add(department.getDepartmentHead());
        }

        return departmentHeads;
    }

    // Courses
    public List<Course> getCourses() {
        ArrayList<Course> courses = new ArrayList<Course>();
        for (Professor professor : getProfessors()) {
            courses.addAll(professor.getCourses());
        }

        return courses;
    }

    // Students
    public List<Student> getStudents() {
        ArrayList<Student> students = new ArrayList<Student>();
        for (Course course : getCourses()) {
            // A student can be in multiple courses - Need to check for duplicates
            for (Student student : course.getStudents()) {
                if (!students.contains(student))
                    students.add(student);
            }
        }

        return students;
    }

    public Student checkStudentID(String studentID) {
        for (Student student : getStudents()) {
            if (student.getStudentID().equals(studentID)) {
                return student;
            }
        }

        return null;
    }

    @Override
    public String toString() {
        return "University{name=" + name + ", location=" + location + ", rating=" + rating + "}";
    }
}
