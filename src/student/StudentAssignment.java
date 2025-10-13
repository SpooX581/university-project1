package student;

import java.util.UUID;

// School
import school.Assignment;

// Exceptions
import exceptions.TooManyInstancesException;

// Main
import main.Main;

public class StudentAssignment {
  // INSTANCE CONSTANTS
  private static int TOTAL_INSTANCES = 0;

  // Instance Variables
  private UUID studentAssignmentID;
  private Assignment assignmentInfo;
  private double grade;
  private boolean submitted;
  private boolean graded;

  // Constructor
  public StudentAssignment(Assignment assignmentInfo) throws TooManyInstancesException {
    // Instance Constants
    if (TOTAL_INSTANCES >= Main.MAX_INSTANCES) {
      throw new TooManyInstancesException(
          "Too many instances of StudentAssignment. Maximum allowed is " + Main.MAX_INSTANCES);
    } else {
      TOTAL_INSTANCES++;
    }

    this.studentAssignmentID = UUID.randomUUID();
    this.assignmentInfo = assignmentInfo;
    this.grade = 0;
    this.submitted = false;
    this.graded = false;
  }

  // Getters & Setters
  public UUID getStudentAssignmentID() {
    return studentAssignmentID;
  }

  public double getGrade() {
    return grade;
  }

  public void setGrade(double grade) {
    this.grade = grade;
  }

  public boolean isGraded() {
    return graded;
  }

  public void setGraded(boolean graded) {
    this.graded = graded;
  }

  public boolean isSubmitted() {
    return submitted;
  }

  public void setSubmitted(boolean submitted) {
    this.submitted = submitted;
  }

  public Assignment getAssignmentInfo() {
    return assignmentInfo;
  }

  // Override Methods
  @Override
  public String toString() {
    return "StudentAssignment{assignment=" + assignmentInfo.getName() + ", grade=" + grade + ", submitted=" + submitted
        + ", graded=" + graded + "}";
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
