import java.util.Date;

public class Assignment {
    private String title;
    private Date dueDate;
    private double maxScore;
    private Double scoreReceived; 
    private boolean submitted;

    public Assignment(String title, Date dueDate, double maxScore) {
        this.title = title;
        this.dueDate = dueDate;
        this.maxScore = maxScore;
        this.scoreReceived = null; 
        this.submitted = false;
    }

    public void submit() {
        this.submitted = true;
        System.out.println("Assignment submitted.");
    }

    public void grade(double score) {
        if (!submitted) {
            System.out.println("Please submit the assignment first.");
            return;
        }
        if (score > maxScore) {
            System.out.println("That score has exceeded the max");
            return;
        }
        this.scoreReceived = score;
        System.out.println("Assignment \"" + title + "\" graded: " + score + "/" + maxScore);
    }

    public String getTitle() {
        return title;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public double getMaxScore() {
        return maxScore;
    }

    public Double getScoreReceived() {
        return scoreReceived;
    }

    public boolean isSubmitted() {
        return submitted;
    }

    public boolean isGraded() {
        return scoreReceived != null;
    }
}
