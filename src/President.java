public class President extends Staff {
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

  @Override
  public String toString() {
    return "President{name=" + this.getName() + ", universityName=" + this.university.getName() + "}";
  }
}
