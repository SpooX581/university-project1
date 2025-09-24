public class President {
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
    String role = "President";
    // super(name, role);
    this.university = university;
  }

  // @Override
  // public String toString() {
  //   return "President{name=" + this.getName() +  ", universityName=" + this.university.getName() + "}";
  // }

  // @Override
  // public void addProfessor(Department department, Course course, Professor professor) {
  //   IMPLEMENT ADD Professor TO COURSE
  // }

  // @Override
  // public void removeProfessor(Department department, Course course, UUID professorID) {
  //     IMPLEMENT REMOVE Professor TO COURSE
  // }
}
