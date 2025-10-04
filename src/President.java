public class President extends Staff implements DepartmentManager {
  private University university;

  // Getters & Setters
  public University getUniversity() {
    return this.university;
  }

  public void setUniversity(University university) {
    this.university = university;
  }

  // Constructor
  public President(String name, University university) {
    super(name, 1);
    this.university = university;
  }

  

  // DepartmkentManager Interface methods
 @Override
  public void addProfessor(Department department, Professor professor) {
    // IMPLEMENT LATER
  }

  @Override
  public void removeProfessor(Department department, Professor professor) {
    // IMPLEMENT LATER
  }

  @Override
  public void addCourse(Department department, Course course) {
    // IMPLEMENT LATER
  }

  @Override
  public void removeCourse(Department department, Course course) {
    // IMPLEMENT LATER
  }

    @Override
  public String toString() {
    return "President{name=" + this.getName() +  ", universityName=" + this.university.getName() + "}";
  }
}
