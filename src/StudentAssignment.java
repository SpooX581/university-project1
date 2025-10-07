public class StudentAssignment {
  private Assignment assignmentInfo;
  private int grade;
  private boolean submitted;

  public StudentAssignment(Assignment assignmentInfo) {
    this.assignmentInfo = assignmentInfo;
    this.grade = 0;
    this.submitted = false;
  }

  // Grade
  public int getGrade() {
    return grade;
  }

  public void setGrade(int grade) {
    this.grade = grade;
  }

  // Submitted
  public boolean isSubmitted() {
    return submitted;
  }

  public void setSubmitted(boolean submitted) {
    this.submitted = submitted;
  }

  // Assignment
  public Assignment getAssignmentInfo() {
    return assignmentInfo;
  }
}
