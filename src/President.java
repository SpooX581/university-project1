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

  public void addDepartment(Department department) {
    if (university != null && department != null) {
      if (!university.getDepartments().contains(department)) {
        university.addDepartment(department);
          System.out.println("Department '" + department.getName() + "' was added.");
      } 
      else {
        System.out.println("Department '" + department.getName() + "' already exists.");
      }
    } 
    else {
      System.out.println("Unable to add department. Please check your input.");
    }
  }

  @Override
  public String toString() {
    return "President{name=" + this.getName() + ", universityName=" + this.university.getName() + "}";
  }

  @Override
  public void addCourse(Course course) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'addCourse'");
  }

  @Override
  public void removeCourse(Course course) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'removeCourse'");
  }
}
