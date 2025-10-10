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

  // Methods
  private boolean checkDepartment(Department department) {
    return this.department.equals(department);
  }

  // DepartmkentManager Interface methods
  @Override
  public void addProfessor(Department department, Professor professor) {
    if (checkDepartment(department)) {
      department.addProfessor(professor);
    }

    // ! THROW EXCEPTION: NOT AUTHORIZED TO MANAGE THIS DEPARTMENT
  }

  @Override
  public void removeProfessor(Department department, Professor professor) {
    if (checkDepartment(department)) {
      department.removeProfessor(professor);
    }

    // ! THROW EXCEPTION: NOT AUTHORIZED TO MANAGE THIS DEPARTMENT
  }

  @Override
  public void addCourse(Department department, Course course) {
    if (checkDepartment(department)) {
      department.addCourse(course);
    }

    // ! THROW EXCEPTION: NOT AUTHORIZED TO MANAGE THIS DEPARTMENT
  }

  @Override
  public void removeCourse(Department department, Course course) {
    if (checkDepartment(department)) {
      department.removeCourse(course);
    }

    // ! THROW EXCEPTION: NOT AUTHORIZED TO MANAGE THIS DEPARTMENT
  }

  @Override
  public String toString() {
    return "DepartmentHead{name=" + this.getName() + ", departmentName=" + this.department.getName() + "}";
  }
}
