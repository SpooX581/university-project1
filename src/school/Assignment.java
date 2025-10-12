package school;

import java.time.LocalDate;
import java.util.UUID;

// Assignment Info (NOT Assigment class for Student)
public class Assignment {
    private UUID assignmentID;
    private Course course;
    private String name;
    private LocalDate dueDate;
    private double maxScore;

    // Constructor
    public Assignment(String name, LocalDate dueDate, double maxScore, Course course) {
        this.assignmentID = UUID.randomUUID();
        this.course = course;
        this.name = name;
        this.maxScore = maxScore;
        this.dueDate = dueDate;

        if (course != null)
            course.addAssignment(this);
    }

    // Getters & Setter
    // Assignment ID
    public UUID getAssignmentID() {
        return assignmentID;
    }

    // Course
    public Course getCourse() {
        return course;
    }

    // Name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Due Date
    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    // Max Score
    public double getMaxScore() {
        return maxScore;
    }

    public void setMaxScore(double maxScore) {
        this.maxScore = maxScore;
    }

    @Override
    public String toString() {
        return "Assignment{name=" + name + ", dueDate=" + dueDate + ", maxScore=" + maxScore + "}";
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof Assignment) {
            Assignment otherAssignment = (Assignment) other;
            if (this.assignmentID.equals(otherAssignment.getAssignmentID()))
                return true;
        }

        return false;
    }

    @Override
    public int hashCode() {
        return assignmentID.hashCode();
    }
}
