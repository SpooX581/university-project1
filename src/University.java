import java.util.*;

public class University {
    private String name;
    private List<Department> departments;
    private String location;
    private double rating;
    private List<Professor> professors;
    private List<Course> courses;
    private List<Student> students;

    public University(String name, String location, double rating) {
        this.name = name;
        this.location = location;
        this.rating = rating;
        this.departments = new ArrayList<>();
        this.professors = new ArrayList<>();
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

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    // Courses
    public void addCourse(Course course) {
        courses.add(course);
    }

    public List<Course> getCourses() {
        return this.courses;
    }

    // Professors
    public void addProfessor(Professor professor) {
        professors.add(professor);
    }

    public List<Professor> getProfessors() {
        return this.professors;
    }

    // Students
    public void addStudent(Student student) {
        students.add(student);
    }

    public List<Student> getStudents() {
        return this.students;
    }

    public Student checkStudentID(String studentID) {
        for (Student student : students) {
            if (student.getStudentID().equals(studentID)) {
                return student;
            }
        }

        return null;
    }

    // university - department - course - Professor
    // public boolean checkProfessorExist(UUID ProfessorID) {
    // for (Department dep : departments) {
    // for (Course cou : dep.getCourses()) {
    // for (Professor prof : cou.getProfessors()) {
    // if (prof.getId().equals(ProfessorID)) {
    // return true;
    // }
    // }
    // }
    // }
    // return false;
    // }

    // public boolean checkDepartmentExist(UUID departmentID) {
    // for (Department dep : departments) {
    // if (dep.getId().equals(departmentID)) {
    // return true;
    // }
    // }
    // return false;
    // }

    // public boolean checkCourseExist(UUID courseID) {
    // for (Department dep : departments) {
    // for (Course cou : dep.getCourses()) {
    // if (cou.getId().equals(courseID)) {
    // return true;
    // }
    // }
    // }
    // return false;
    // }

    // getALL
    // public List<Professor> getAllProfessors() {
    // List<Professor> allProfessors = new ArrayList<>();
    // for (Department dep : departments) {
    // for (Course cou : dep.getCourses()) {
    // for (Professor prof : cou.getProfessors()) {
    // allProfessors.add(prof);
    // }
    // }
    // }
    // return allProfessors;
    // }

    // public List<Course> getAllCourses() {
    // List<Course> allCourses = new ArrayList<>();
    // for (Department dep : departments) {
    // for (Course cou : dep.getCourses()) {
    // allCourses.add(cou);
    // }
    // return allCourses;
    // }
    // }
}
