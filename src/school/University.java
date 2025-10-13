package school;

import java.util.*;

// Main
import main.Main;

// Staff
import staff.departmentHead.DepartmentHead;
import staff.Staff;
import staff.president.President;
import staff.professor.Professor;

// Student
import student.Student;

// Exceptions
import exceptions.TooManyInstancesException;

public class University {
    // INSTANCE CONSTANTS
    private static int TOTAL_INSTANCES = 0;

    // Instance Variables
    private UUID universityID;
    private String name;
    private List<Department> departments;
    private String location;
    private double rating;
    private President president;
    private List<Student> students;
    private List<Professor> professors;
    private List<Course> courses;

    // Constructor
    public University(String name, String location, double rating) throws TooManyInstancesException {
        if (TOTAL_INSTANCES >= Main.MAX_INSTANCES) {
            throw new TooManyInstancesException(
                    "Too many instances of University. Maximum allowed is " + Main.MAX_INSTANCES);
        } else {
            TOTAL_INSTANCES++;
        }

        this.universityID = UUID.randomUUID();
        this.name = name;
        this.location = location;
        this.rating = rating;
        this.departments = new ArrayList<>();
        this.president = null;
        this.students = new ArrayList<>();
        this.professors = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    // Getters & Setters
    public UUID getUniversityID() {
        return universityID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public President getPresident() {
        return president;
    }

    public void setPresident(President president) {
        this.president = president;
    }

    public List<Professor> getProfessors() {
        return professors;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public List<Student> getStudents() {
        return students;
    }

    // Methods
    public void addDepartment(Department department) {
        if (!departments.contains(department))
            departments.add(department);
    }

    public void removeDepartment(Department department) {
        if (departments.contains(department)) {
            departments.remove(department);
        }
    }

    public Staff checkStaffID(String staffID, int role) {
        if (role == 1) {
            for (Professor professor : professors) {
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

    public List<DepartmentHead> getDepartmentHeads() {
        ArrayList<DepartmentHead> departmentHeads = new ArrayList<DepartmentHead>();
        for (Department department : departments) {
            departmentHeads.add(department.getDepartmentHead());
        }

        return departmentHeads;
    }

    public void addProfessor(Professor professor) {
        if (!professors.contains(professor))
            professors.add(professor);
    }

    public void removeProfessor(Professor professor) {
        if (professors.contains(professor))
            professors.remove(professor);
    }

    public void addCourse(Course course) {
        if (!courses.contains(course))
            courses.add(course);
    }

    public void removeCourse(Course course) {
        if (courses.contains(course))
            courses.remove(course);
    }

    public void addStudent(Student student) {
        if (!students.contains(student))
            students.add(student);
    }

    public void removeStudent(Student student) {
        if (students.contains(student))
            students.remove(student);
    }

    public Student checkStudentID(String studentID) {
        for (Student student : students) {
            if (student.getStudentID().equals(studentID)) {
                return student;
            }
        }

        return null;
    }

    // Override Methods
    @Override
    public String toString() {
        return "University{name=" + name + ", universityID=" + universityID + ", location=" + location + ", rating="
                + rating + "}";
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof University) {
            University otherUniversity = (University) other;
            if (this.universityID.equals(otherUniversity.getUniversityID()))
                return true;
        }

        return false;
    }

    @Override
    public int hashCode() {
        return universityID.hashCode();
    }
}
