import java.util.ArrayList;
import java.util.HashMap;
import java.time.LocalDate;
import java.util.Collections;

public class Student {
    private String name;
    private String studentID;
    private ArrayList<Course> courses;
    private HashMap<Course, ArrayList<StudentAssignment>> assignments;
    private double gpa;

    public Student(String name, String studentID) {
        this.name = name;
        this.studentID = studentID;
        this.courses = new ArrayList<>();
        this.assignments = new HashMap<>();
        this.gpa = 0.0;
    }

    // Name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Student ID
    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    // Courses
    public ArrayList<Course> getCourses() {
        return courses;
    }

    public void setCourses(ArrayList<Course> courses) {
        this.courses = courses;
    }

    // GPA
    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    // public void calculateGPA() {
    // double newGPA = 0.0;

    // for (Course course : courses) {
    // // come back when courses is done
    // }

    // setGpa(newGPA);
    // }

    // Assignments
    public ArrayList<StudentAssignment> getAssignments() {
        ArrayList<StudentAssignment> allAssignments = new ArrayList<StudentAssignment>();

        for (ArrayList<StudentAssignment> studentAssignments : assignments.values()) {
            for (StudentAssignment a : studentAssignments) {
                allAssignments.add(a);
            }
        }

        return allAssignments;
    }

    public ArrayList<StudentAssignment> getAssignments(Course course) {
        return assignments.get(course);
    }

    public ArrayList<StudentAssignment> getAssignments(Boolean hideSubmitted) {
        ArrayList<StudentAssignment> nonSubmittedAssignments = new ArrayList<StudentAssignment>();

        for (ArrayList<StudentAssignment> studentAssignments : assignments.values()) {
            for (StudentAssignment a : studentAssignments) {
                if (!a.isSubmitted())
                    nonSubmittedAssignments.add(a);
            }
        }

        return nonSubmittedAssignments;
    }

    public ArrayList<StudentAssignment> getAssignmentsSortedByDueDate() {
        ArrayList<StudentAssignment> sortedStudentAssignments = new ArrayList<StudentAssignment>();

        // Add all student assignments to the sorted list
        for (ArrayList<StudentAssignment> studentAssignments : assignments.values()) {
            for (StudentAssignment a : studentAssignments) {
                sortedStudentAssignments.add(a);
            }
        }

        // Sort by Due Date
        Collections.sort(sortedStudentAssignments,
                (a, b) -> a.getAssignmentInfo().getDueDate().compareTo(b.getAssignmentInfo().getDueDate()));

        return sortedStudentAssignments;
    }

    public void addAssignment(Assignment assignment) {
        Course course = assignment.getCourse();

        // Check if the student is in the course
        if (courses.contains(course)) {
            // Add New Student Assignment
            ArrayList<StudentAssignment> studentAssignments = assignments.get(course);
            StudentAssignment newStudentAssignment = new StudentAssignment(assignment);
            studentAssignments.add(newStudentAssignment);
        }
    }

    public void removeAssignment(Assignment assignment) {
        Course course = assignment.getCourse();

        // Check if the student is in the course
        if (courses.contains(course)) {
            ArrayList<StudentAssignment> studentAssignments = assignments.get(course);

            // Check if the assignment is in the student assignments
            StudentAssignment matchingStudentAssignment = null;
            for (StudentAssignment a : studentAssignments) {
                if (a.getAssignmentInfo().getAssignmentID().equals(assignment.getAssignmentID())) {
                    matchingStudentAssignment = a;
                }
            }

            if (matchingStudentAssignment != null) {
                studentAssignments.remove(matchingStudentAssignment);
            }

            // THROW EXCEPTION: ASSIGNMENT IS NOT IN THE STUDENT'S ASSIGNMENTS
        }

        // THROW EXCEPTION: STUDENT IS NOT IN THIS COURSE
    }

    public void completeAssignment(StudentAssignment subbmittedAssignment) {
        subbmittedAssignment.setSubmitted(true);
    }

    // Courses
    public void enrollCourse(Course course) {
        if (!courses.contains(course)) {
            // Add course
            courses.add(course);

            // Add this student to the Course's Students
            course.addStudent(this);

            // Add Course Assignments
            ArrayList<Assignment> courseAssignments = course.getAssignments();
            ArrayList<StudentAssignment> studentAssignments = new ArrayList<StudentAssignment>();

            // Create Student Assignments from the Course Assignments
            for (Assignment a : courseAssignments) {
                StudentAssignment newStudentAssignment = new StudentAssignment(a);
                studentAssignments.add(newStudentAssignment);
            }

            // Add the new student assignments to Student
            assignments.put(course, studentAssignments);
        }
    }

    public void dropCourse(Course course) {
        if (courses.contains(course)) {
            // Remove Course
            courses.remove(course);

            // Remove this student from Course's students
            course.removeStudent(this);

            // Remove the assignments for this course
            assignments.remove(course);
        }
    }

    @Override
    public String toString() {
        return "Student{name=" + name + ", studentID=" + studentID + ", GPA=" + gpa + "}";
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof Student) {
            Student otherStudent = (Student) other;
            if (this.studentID.equals(otherStudent.getStudentID()))
                return true;
        }

        return false;
    }

    @Override
    public int hashCode() {
        return studentID.hashCode();
    }
}
