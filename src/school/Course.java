package school;

import java.util.ArrayList;
import java.util.UUID;
import exceptions.AssignmentNotFoundException;

// Main
import main.Main;

// Staff
import staff.professor.Professor;

// Student
import student.Student;
import student.StudentAssignment;

// Exceptions
import exceptions.TooManyInstancesException;

public class Course {
    // INSTANCE CONSTANTS
    private static int TOTAL_INSTANCES = 0;

    // Instance Variables
    private UUID courseID;
    private String name;
    private Professor professor;
    private ArrayList<Student> students;
    private ArrayList<Assignment> assignments;
    private Department department;

    // Course with professor
    public Course(String name, Professor professor, Department department) throws TooManyInstancesException {
        // Instance Constants
        if (TOTAL_INSTANCES >= Main.MAX_INSTANCES) {
            throw new TooManyInstancesException(
                    "Too many instances of Course. Maximum allowed is " + Main.MAX_INSTANCES);
        } else {
            TOTAL_INSTANCES++;
        }

        this.courseID = UUID.randomUUID();
        this.name = name;
        this.professor = professor;
        this.students = new ArrayList<Student>();
        this.assignments = new ArrayList<Assignment>();
        this.department = department;

        // Add Course to Profesor
        if (professor != null) {
            professor.addCourse(this);

            // Add Course to University & Department
            if (department != null) {
                addCourseToDepartment(department);
            }
        }
    }

    // Course without professor
    public Course(String name, Department department) throws TooManyInstancesException {
        // Instance Constants
        if (TOTAL_INSTANCES >= Main.MAX_INSTANCES) {
            throw new TooManyInstancesException(
                    "Too many instances of Course. Maximum allowed is " + Main.MAX_INSTANCES);
        } else {
            TOTAL_INSTANCES++;
        }

        this.courseID = UUID.randomUUID();
        this.name = name;
        this.students = new ArrayList<Student>();
        this.assignments = new ArrayList<Assignment>();
        this.department = department;

        // Add Course to Department & University
        if (department != null) {
            addCourseToDepartment(department);
        }

        // If there is no professor, set the substitute professor
        Professor substituteProfessor = department.getSubstituteProfessor();
        this.professor = substituteProfessor;
        substituteProfessor.addCourse(this);
    }

    // Helpers
    private void addCourseToDepartment(Department department) {
        if (department != null) {
            department.addCourse(this);
            department.getUniversity().addCourse(this);
        }
    }

    // Getter & Setter
    public UUID getCourseID() {
        return courseID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        if (this.professor != null) {
            this.professor = professor;

            professor.addCourse(this);
        }
    }

    public Department getDepartment() {
        return department;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public void setStudents(ArrayList<Student> students) {
        this.students = students;
    }

    public void addStudent(Student student) throws TooManyInstancesException {
        if (!students.contains(student)) {
            // Add student to Students
            students.add(student);

            // Add this course to Student's Courses
            student.enrollCourse(this);
        }
    }

    public void removeStudent(Student student) {
        if (students.contains(student)) {
            // Remove Student
            students.remove(student);

            // Remove this course from Student's Courses
            student.dropCourse(this);
        }
    }

    public ArrayList<Student> getNotGradedStudents(Assignment assignment) throws AssignmentNotFoundException {
        if (assignments.contains(assignment)) {
            ArrayList<Student> notGradedStudents = new ArrayList<Student>();
            for (Student s : students) {
                for (StudentAssignment studentAssignment : s.getAssignments()) {
                    if (studentAssignment.getAssignmentInfo().equals(assignment) && !studentAssignment.isGraded()) {
                        notGradedStudents.add(s);
                    }
                }
            }

            return notGradedStudents;
        }

        throw new AssignmentNotFoundException("Assignment '" + assignment.getName() + "' not found in this course!");
    }

    // Assignments
    public ArrayList<Assignment> getAssignments() {
        return assignments;
    }

    public void setAssignments(ArrayList<Assignment> assignments) {
        this.assignments = assignments;
    }

    public void addAssignment(Assignment assignment) throws TooManyInstancesException {
        if (!assignments.contains(assignment)) {
            // Add Assignment
            assignments.add(assignment);

            // Add new assignment to all students in this course
            for (Student s : students) {
                s.addAssignment(assignment);
            }
        }
    }

    public void removeAssignment(Assignment assignment) throws AssignmentNotFoundException {
        if (assignments.contains(assignment)) {
            // Remove Assignment
            assignments.remove(assignment);

            // Remove Assignment from students
            for (Student s : students) {
                s.removeAssignment(assignment);
            }
        } else {
            throw new AssignmentNotFoundException(
                    "Assignment '" + assignment.getName() + "' not found in this course!");
        }
    }

    // Other Methods
    @Override
    public String toString() {
        return "Course{name=" + name + ", courseID=" + courseID + ", professor=" + professor != null
                ? professor.getName()
                : "N/A" + "}";
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof Course) {
            Course otherCourse = (Course) other;
            if (this.courseID.equals(otherCourse.getCourseID()))
                return true;
        }

        return false;
    }

    @Override
    public int hashCode() {
        return courseID.hashCode();
    }
}
