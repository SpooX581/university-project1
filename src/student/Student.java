package student;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;

// School
import school.Assignment;
import school.Course;
import school.University;

// Exceptions
import exceptions.TooManyInstancesException;

// Main
import main.Main;

public class Student {
    // INSTANCE CONSTANTS
    private static int TOTAL_INSTANCES = 0;
    private static ArrayList<Integer> STUDENT_IDS = new ArrayList<>();

    // Instance Variables
    private String name;
    private String studentID;
    private University university;
    private ArrayList<Course> courses;
    private HashMap<Course, ArrayList<StudentAssignment>> assignments;

    // Constructors
    public Student(String name, String studentID, University university) throws TooManyInstancesException {
        // Instance Constants
        if (TOTAL_INSTANCES >= Main.MAX_INSTANCES) {
            throw new TooManyInstancesException(
                    "Too many instances of Student. Maximum allowed is " + Main.MAX_INSTANCES);
        } else {
            TOTAL_INSTANCES++;
        }

        this.name = name;
        this.studentID = studentID;
        this.university = university;
        this.courses = new ArrayList<>();
        this.assignments = new HashMap<>();

        if (university != null)
            university.addStudent(this);
    }

    public Student(String name, University university) throws TooManyInstancesException {
        // Instance Constants
        if (TOTAL_INSTANCES >= Main.MAX_INSTANCES) {
            throw new TooManyInstancesException(
                    "Too many instances of Student. Maximum allowed is " + Main.MAX_INSTANCES);
        } else {
            TOTAL_INSTANCES++;
        }

        this.name = name;
        this.studentID = randomStudentIDGen();
        this.university = university;
        this.courses = new ArrayList<>();
        this.assignments = new HashMap<>();

        if (university != null)
            university.addStudent(this);
    }

    // Getters & Setters
    public University getUniversity() {
        return university;
    }

    public void setUniversity(University university) {
        if (university != null) {
            this.university = university;
            university.addStudent(this);
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public void setCourses(ArrayList<Course> courses) {
        this.courses = courses;
    }

    // Methods
    private String randomStudentIDGen() {
        int studentID = 100_000_000 + (int) (Math.random() * 900_000_000);
        if (STUDENT_IDS.contains(studentID)) {
            return randomStudentIDGen();
        }

        STUDENT_IDS.add(studentID);
        return String.valueOf(studentID);
    }

    public double calculateGPA() {
        double gpaSum = 0.0;
        int numOfGradedCourses = 0;
        for (Course course : courses) {
            ArrayList<StudentAssignment> courseAssignments = assignments.get(course);
            ArrayList<StudentAssignment> gradedCourseAssignments = new ArrayList<StudentAssignment>();
            for (StudentAssignment assignment : courseAssignments) {
                if (assignment.isGraded()) {
                    gradedCourseAssignments.add(assignment);
                }
            }

            if (gradedCourseAssignments.size() > 0) {
                double totalCourseAssignmentPoints = 0.0;
                double numOfGradedAssignments = 0.0;
                for (StudentAssignment assignment : courseAssignments) {
                    if (assignment.isGraded()) {
                        double assignmentMaxScore = assignment.getAssignmentInfo().getMaxScore();
                        double assignmentGradePct = assignment.getGrade() / assignmentMaxScore;
                        /*
                         * Convert the assignment grade percentage to a score out of 100 - Not all max
                         * scores are out of 100
                         */
                        totalCourseAssignmentPoints += assignmentGradePct * 100.0;
                        numOfGradedAssignments += 1.0;
                    }
                }

                // Calculate the course grade
                double totalPossibleCourseAssignmentPoints = numOfGradedAssignments * 100.0;
                double courseGrade = (totalCourseAssignmentPoints / totalPossibleCourseAssignmentPoints) * 100.0;
                if (courseGrade >= 90) {
                    gpaSum += 4.0;
                } else if (courseGrade >= 80) {
                    gpaSum += 3.0;
                } else if (courseGrade >= 70) {
                    gpaSum += 2.0;
                } else if (courseGrade >= 60) {
                    gpaSum += 1.0;
                } else {
                    gpaSum += 0.0;
                }

                numOfGradedCourses += 1;
            }
        }

        if (numOfGradedCourses == 0)
            return 0.0;

        return gpaSum / numOfGradedCourses;
    }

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
                if (hideSubmitted) {
                    // Hide submitted assignments
                    if (!a.isSubmitted()) {
                        nonSubmittedAssignments.add(a);
                    }
                } else {
                    // Show submitted assignments
                    if (a.isSubmitted()) {
                        nonSubmittedAssignments.add(a);
                    }
                }

            }

        }

        return nonSubmittedAssignments;
    }

    public ArrayList<StudentAssignment> getGradedAssignments() {
        ArrayList<StudentAssignment> gradedAssignments = new ArrayList<StudentAssignment>();
        for (ArrayList<StudentAssignment> studentAssignments : assignments.values()) {
            for (StudentAssignment a : studentAssignments) {
                if (a.isGraded()) {
                    gradedAssignments.add(a);
                }
            }
        }
        return gradedAssignments;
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

    public boolean checkAssignmentSubmitted(Assignment assignment) {
        Course course = assignment.getCourse();
        ArrayList<StudentAssignment> studentAssignments = assignments.get(course);
        for (StudentAssignment a : studentAssignments) {
            if (a.getAssignmentInfo().getAssignmentID().equals(assignment.getAssignmentID())) {
                return a.isSubmitted();
            }
        }
        return false;
    }

    public void addAssignment(Assignment assignment) throws TooManyInstancesException {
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
            for (StudentAssignment a : studentAssignments) {
                if (a.getAssignmentInfo().getAssignmentID().equals(assignment.getAssignmentID())) {
                    studentAssignments.remove(a);
                    break;
                }
            }
        }
    }

    public void completeAssignment(StudentAssignment subbmittedAssignment) {
        subbmittedAssignment.setSubmitted(true);
    }

    public void enrollCourse(Course course) throws TooManyInstancesException {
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

    // For when a course is being removed from the university
    public void removeCourse(Course course) {
        if (courses.contains(course)) {
            // Remove Course
            courses.remove(course);

            // Remove the assignments for this course
            assignments.remove(course);
        }
    }

    // Drop a course
    public void dropCourse(Course course) {
        if (courses.contains(course)) {
            // Remove Course
            removeCourse(course);

            // Remove this student from Course's students
            course.removeStudent(this);
        }
    }

    // Override Methods
    @Override
    public String toString() {
        return "Student{name=" + name + ", studentID=" + studentID + ", university=" + university.getName() + ", GPA="
                + calculateGPA() + "}";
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
