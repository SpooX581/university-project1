public class DepartmentHead extends Staff implements DepartmentManager {
  private Department department;

  // Constructor
  public DepartmentHead(String name, Department department, String staffID) {
    super(name, 2, staffID);
    this.department = department;

    if (department != null)
      department.setDepartmentHead(this);
  }

  // Getters & Setters
  public Department getDepartment() {
    return this.department;
  }

  public void setDepartment(Department department) {
    this.department = department;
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
    return "DepartmentHead{name=" + this.getName() + ", departmentName=" + this.department.getName() + "}";
  }
}
