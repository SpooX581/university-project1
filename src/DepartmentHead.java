public class DepartmentHead extends Staff implements ProfessorManager {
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

  public void addCourse(Course course) {
    Department courseDepartment = course.getProfessor().getDepartment();
    if (checkDepartment(courseDepartment)) {
      this.department.addCourse(course);
    }

    // ! THROW EXCEPTION: NOT AUTHORIZED TO MANAGE THIS DEPARTMENT
  }

  public void removeCourse(Course course) {
    Department courseDepartment = course.getProfessor().getDepartment();
    if (checkDepartment(courseDepartment)) {
      this.department.removeCourse(course);
    }

    // ! THROW EXCEPTION: NOT AUTHORIZED TO MANAGE THIS DEPARTMENT
  }

  // DepartmkentManager Interface methods
  @Override
  public void addProfessor(Professor professor) {
    if (checkDepartment(professor.getDepartment())) {
      this.department.addProfessor(professor);
    }

    // ! THROW EXCEPTION: NOT AUTHORIZED TO MANAGE THIS DEPARTMENT
  }

  @Override
  public void removeProfessor(Professor professor) {
    if (checkDepartment(professor.getDepartment())) {
      this.department.removeProfessor(professor);
    }

    // ! THROW EXCEPTION: NOT AUTHORIZED TO MANAGE THIS DEPARTMENT
  }

  @Override
  public String toString() {
    return "DepartmentHead{name=" + this.getName() + ", departmentName=" + this.department.getName() + "}";
  }
}
