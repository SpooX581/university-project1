import java.util.UUID;

public class StudentAssignment {
  private UUID studentAssignmentID;
  private Assignment assignmentInfo;
  private int grade; // Decimal: 0.5 = 50%, 0.9 = 90%, etc. (Percentage of assignmentInfo.maxScore)
  private boolean submitted;
  private boolean graded;

  public StudentAssignment(Assignment assignmentInfo) {
    this.studentAssignmentID = UUID.randomUUID();
    this.assignmentInfo = assignmentInfo;
    this.grade = 0;
    this.submitted = false;
    this.graded = false;
  }

  // Student Assignment ID
  public UUID getStudentAssignmentID() {
    return studentAssignmentID;
  }

  // Grade
  public int getGrade() {
    return grade;
  }

  public void setGrade(int grade) {
    this.grade = grade;
  }

  // Graded
  public boolean isGraded() {
    return graded;
  }

  public void setGraded(boolean graded) {
    this.graded = graded;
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

  @Override
  public String toString() {
    return "StudentAssignment{assignment=" + assignmentInfo.getName() + ", grade=" + grade + ", submitted=" + submitted
        + "}";
  }

  @Override
  public boolean equals(Object other) {
    if (other instanceof StudentAssignment) {
      StudentAssignment otherStudentAssignment = (StudentAssignment) other;
      if (this.studentAssignmentID.equals(otherStudentAssignment.getStudentAssignmentID()))
        return true;
    }

    return false;
  }

  @Override
  public int hashCode() {
    return studentAssignmentID.hashCode();
  }
}
