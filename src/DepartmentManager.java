interface DepartmentManager {
    void addProfessor(Department department, Professor professor);

    void removeProfessor(Department department, Professor professor);

    void addCourse(Department department, Course course);

    void removeCourse(Department department, Course course);
}