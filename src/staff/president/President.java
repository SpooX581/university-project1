package staff.president;

// School
import school.Course;
import school.Department;
import school.University;

// Staff
import staff.Staff;
import staff.professor.Professor;

// Student
import student.Student;

// Exceptions
import exceptions.TooManyInstancesException;

public class President extends Staff {
  private University university;

  // Constructor
  public President(String name, String staffID, University university) throws TooManyInstancesException {
    super(name, 3, staffID);
    this.university = university;

    if (university != null)
      university.setPresident(this);
  }

  // Getters & Setters
  public University getUniversity() {
    return this.university;
  }

  public void setUniversity(University university) {
    this.university = university;
  }

  // Methods
  public void addDepartment(Department department) {
    if (university != null && department != null) {
      if (!university.getDepartments().contains(department)) {
        university.addDepartment(department);
      }
    }
  }

  public void removeDepartment(Department department) {
    if (university != null && department != null) {
      if (university.getDepartments().contains(department)) {
        // Remove Department From University
        university.removeDepartment(department);

        // Remove All Courses in the Department from Students
        for (Course course : department.getCourses()) {
          // Remove all courses fronm University
          university.removeCourse(course);

          for (Student student : course.getStudents()) {
            student.removeCourse(course);
          }
        }

        // Remove All Professors in the Department from University
        for (Professor professor : department.getProfessors()) {
          university.removeProfessor(professor);
        }
      }
    }
  }

  // Override Methods
  @Override
  public String toString() {
    return "President{name=" + this.getName() + ", universityName=" + this.university.getName() + "}";
  }
}
