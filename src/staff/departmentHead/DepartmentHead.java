package staff.departmentHead;

import java.util.ArrayList;
import exceptions.UnauthorizedDepartmentAccessException;


// School
import school.Course;
import school.Department;

// Staff
import staff.CourseManager;
import staff.Staff;
import staff.professor.Professor;

// Student
import student.Student;

public class DepartmentHead extends Staff implements CourseManager {
  private Department department;

  // Constructor
  public DepartmentHead(String name, Department department, String staffID) {
    super(name, 2, staffID);
    this.department = department;

    if (department != null)
      department.setDepartmentHead(this);
  }

  public DepartmentHead(String name, Department department) {
    super(name, 2, department.getUniversity());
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

  public void addProfessor(Professor professor) throws UnauthorizedDepartmentAccessException 
  {
    if (checkDepartment(professor.getDepartment())) {
      // Add Professor to Department's List of Professors
      this.department.addProfessor(professor);

      // Add Professor to University
      this.department.getUniversity().addProfessor(professor);
    }

    // ! THROW EXCEPTION: NOT AUTHORIZED TO MANAGE THIS DEPARTMENT
    else 
    {
        throw new UnauthorizedDepartmentAccessException(
          "DepartmentHead " + getName () + " is not authorized to manage professors in department " + professor.getDepartment ().getName ());
    }
  }

  public void removeProfessor(Professor professor) throws UnauthorizedDepartmentAccessException
  {
    if (checkDepartment(professor.getDepartment())) {
      // Remove Professor from Department's List of Professors
      this.department.removeProfessor(professor);

      // Remove Professor from University
      this.department.getUniversity().removeProfessor(professor);

      // Remove Professor from all Courses that the Professor is teaching
      for (Course course : professor.getCourses()) {
        // Fill the empty professor slot with the substitute professor
        course.setProfessor(this.department.getSubstituteProfessor());
      }
    }

    // ! THROW EXCEPTION: NOT AUTHORIZED TO MANAGE THIS DEPARTMENT
    else 
    {
        throw new UnauthorizedDepartmentAccessException (
            "DepartmentHead " + getName() + " is not authorized to remove professors from department " + professor.getDepartment ().getName ());
    }
  }

  // CourseManager Interface methods
  @Override
  public void addCourse(Course course) throws UnauthorizedDepartmentAccessException 
  {
    if (checkDepartment(course.getDepartment())) {
      // Add Course to Department
      this.department.addCourse(course);

      // Add Course to University
      this.department.getUniversity().addCourse(course);
    }

    // ! THROW EXCEPTION: NOT AUTHORIZED TO MANAGE THIS DEPARTMENT
    else 
    {
        throw new UnauthorizedDepartmentAccessException (
            "DepartmentHead " + getName () + " is not authorized to manage course in department " + course.getDepartment ().getName ());
    }
  }

  @Override
  public void removeCourse(Course course) throws UnauthorizedDepartmentAccessException
  {
    if (checkDepartment(course.getDepartment())) {
      // Remove Course from Professor's Courses
      course.getProfessor().removeCourse(course);

      // Remove Course from Department
      this.department.removeCourse(course);

      // Remove Course from University
      this.department.getUniversity().removeCourse(course);

      // Remove the course from all students in course
      ArrayList<Student> students = course.getStudents();
      for (Student student : students) {
        student.removeCourse(course);
      }
    }

    // ! THROW EXCEPTION: NOT AUTHORIZED TO MANAGE THIS DEPARTMENT
    else 
    {
        throw new UnauthorizedDepartmentAccessException (
            "DepartmentHead " + getName () + " is not authorized to remove course in department " + course.getDepartment ().getName ());
    }
  }

  @Override
  public String toString() {
    return "DepartmentHead{name=" + this.getName() + ", departmentName=" + this.department.getName() + "}";
  }
}
