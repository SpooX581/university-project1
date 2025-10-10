import java.util.*;

public class University {
    private String name;
    private List<Department> departments;
    private String location;
    private double rating;
    private List<Course> courses;
    private List<Student> students;
    private List<Professor> professors;
    private List<DepartmentHead> departmentHeads;
    private President president;

    public University(String name, String location, double rating) {
        this.name = name;
        this.location = location;
        this.rating = rating;
        this.departments = new ArrayList<>();
        this.professors = new ArrayList<>();
        this.departmentHeads = new ArrayList<>();
        this.president = null;
        this.courses = new ArrayList<>();
        this.students = new ArrayList<>();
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

        // THROW EXCEPTION: ALREADY ADDED DEPARTMENT
    }

    // Check staff ID
    public Staff checkStaffID(String staffID, int role) {
        if (role == 1) {
            for (Professor professor : professors) {
                if (professor.getStaffID().equals(staffID)) {
                    return professor;
                }
            }
        } else if (role == 2) {
            for (DepartmentHead departmentHead : departmentHeads) {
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
        return this.professors;
    }

    public void addProfessor(Professor professor) {
        if (!professors.contains(professor))
            professors.add(professor);

        // THROW EXCEPTION: ALREADY ADDED PROFESSOR
    }

    // Department Heads
    public List<DepartmentHead> getDepartmentHeads() {
        return departmentHeads;
    }

    public void addDepartmentHead(DepartmentHead departmentHead) {
        if (!departmentHeads.contains(departmentHead))
            departmentHeads.add(departmentHead);

        // THROW EXCEPTION: ALREADY ADDED DEPARTMENT HEAD
    }

    // Courses
    public List<Course> getCourses() {
        return this.courses;
    }

    public void addCourse(Course course) {
        if (!courses.contains(course))
            courses.add(course);

        // THROW EXCEPTION: ALREADY ADDED COURSE
    }

    // Students
    public List<Student> getStudents() {
        return students;
    }

    public void addStudent(Student student) {
        if (!students.contains(student))
            students.add(student);

        // THROW EXCEPTION: ALREADY ADDED STUDENT
    }

    public Student checkStudentID(String studentID) {
        for (Student student : students) {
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
