package staff;

import exceptions.UnauthorizedDepartmentAccessException;
import school.Course;

public interface CourseManager {
  public void addCourse(Course course) throws UnauthorizedDepartmentAccessException;

  public void removeCourse(Course course) throws UnauthorizedDepartmentAccessException;
}