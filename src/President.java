public class President extends Staff implements ProfessorManager {
  private University university;

  // Constructor
  public President(String name, String staffID, University university) {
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

  // DepartmkentManager Interface methods
  @Override
  public void addProfessor(Professor professor) {
    Department department = professor.getDepartment();
    department.addProfessor(professor);
  }

  @Override
  public void removeProfessor(Professor professor) {
    Department department = professor.getDepartment();
    department.removeProfessor(professor);
  }

  public void addCourse(Course course) {
    Department courseDepartment = course.getProfessor().getDepartment();
    courseDepartment.addCourse(course);
  }

  public void removeCourse(Course course) {
    Department courseDepartment = course.getProfessor().getDepartment();
    courseDepartment.removeCourse(course);
  }

  @Override
  public String toString() {
    return "President{name=" + this.getName() + ", universityName=" + this.university.getName() + "}";
  }
}
