import java.util.Date;
import java.util.UUID;

// Assignment Info (NOT Assigment class for Student)
public class Assignment {
    private UUID assignmentID;
    private Course course;
    private String title;
    private Date dueDate;
    private double maxScore;

    public Assignment(String title, Date dueDate, double maxScore, Course course) {
        this.assignmentID = UUID.randomUUID();
        this.course = course;
        this.title = title;
        this.dueDate = dueDate;
        this.maxScore = maxScore;
    }

    // Assignment ID
    public UUID getAssignmentID() {
        return assignmentID;
    }

    // Course
    public Course getCourse() {
        return course;
    }

    // Title
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    // Due Date
    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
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
        return "Assignment: " + title + ", Due Date: " + dueDate + ", Max Score: " + maxScore;
    }
}
