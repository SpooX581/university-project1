package staff.professor;

import java.time.LocalDate;
import java.util.ArrayList;

// School
import school.Assignment;
import school.Course;
import school.Department;

// Staff
import staff.CourseManager;
import staff.Staff;

// Student
import student.Student;
import student.StudentAssignment;

// Exceptions
import exceptions.AssignmentNotFoundException;
import exceptions.TooManyInstancesException;

public class Professor extends Staff implements CourseManager {
    // Instance Variables
    private ArrayList<Course> courses;
    private Department department;
    private boolean isSubstitute;

    // Constructors
    public Professor(String name, Department department, String staffID, boolean isSubstitute)
            throws TooManyInstancesException {
        super(name, 1, staffID);
        this.department = department;
        this.courses = new ArrayList<Course>();
        this.isSubstitute = isSubstitute;

        // Add Professor to Department
        if (department != null && !isSubstitute) {
            department.addProfessor(this);

            // Add Professor to University
            department.getUniversity().addProfessor(this);
        }
    }

    public Professor(String name, Department department, boolean isSubstitute) throws TooManyInstancesException {
        super(name, 1);
        this.department = department;
        this.courses = new ArrayList<Course>();
        this.isSubstitute = isSubstitute;

        // Add Professor to Department
        if (department != null && !isSubstitute) {
            department.addProfessor(this);

            // Add Professor to University
            department.getUniversity().addProfessor(this);
        }
    }

    // Getters & Setters
    public Department getDepartment() {
        return department;
    }

    public boolean isSubstitute() {
        return isSubstitute;
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public void setCourses(ArrayList<Course> courses) {
        this.courses = courses;
    }

    // Methods
    @Override
    public void addCourse(Course course) {
        if (!courses.contains(course))
            courses.add(course);
    }

    @Override
    public void removeCourse(Course course) {
        if (courses.contains(course))
            courses.remove(course);
    }

    public Assignment addAssignment(Course course, String name, LocalDate dueDate, double maxScore)
            throws TooManyInstancesException {
        if (courses.contains(course)) {
            try {
                // Automatically calls course.addAssignment
                Assignment newAssignment = null;
                newAssignment = new Assignment(name, dueDate, maxScore, course);
                return newAssignment;
            } catch (TooManyInstancesException e) {
                throw e;
            }
        }

        return null;
    }

    public Assignment addAssignment(Course course) throws TooManyInstancesException {
        if (courses.contains(course)) {
            int newAssignmentNum = course.getAssignments().size() + 1;

            // Automatically calls course.addAssignment
            Assignment newAssignment = new Assignment("Assignment " + newAssignmentNum, LocalDate.now(), 100.0, course);
            return newAssignment;
        }

        return null;
    }

    public void removeAssignment(Course course, Assignment assignment) throws AssignmentNotFoundException {
        if (courses.contains(course))
            course.removeAssignment(assignment);
    }

    public void addStudent(Course course, Student student) throws TooManyInstancesException {
        if (courses.contains(course))
            course.addStudent(student);
    }

    public void removeStudent(Course course, Student student) {
        if (courses.contains(course))
            course.removeStudent(student);
    }

    public void assignGrade(Student student, Assignment assignment, double grade) throws IllegalArgumentException {
        Double maxScore = assignment.getMaxScore();
        if (grade < 0.0 || grade > maxScore) {
            throw new IllegalArgumentException("Grade must be between 0 and " + maxScore);
        }

        Course course = assignment.getCourse();
        if (this.courses.contains(course)) {
            ArrayList<StudentAssignment> studentAssignments = student.getAssignments(course);
            for (StudentAssignment a : studentAssignments) {
                if (a.getAssignmentInfo().equals(assignment) && !a.isGraded()) {
                    a.setGrade(grade);
                    a.setGraded(true);
                    System.out.println(
                            "Assigned grade of " + grade + " to " + student.getName() + "'s " + assignment.getName());
                    return;
                }
            }
        }
    }

    // Override Methods
    @Override
    public String toString() {
        return "Professor{name=" + this.getName() + ", department=" + this.getDepartment().getName() + "}";
    }
}