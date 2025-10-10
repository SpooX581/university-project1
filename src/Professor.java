import java.util.ArrayList;
import java.time.LocalDate;

public class Professor extends Staff {
    private ArrayList<Course> courses;
    private Department department;

    // Constructor
    Professor(String name, Department department, String staffID) {
        super(name, 1, staffID);
        this.department = department;
        this.courses = new ArrayList<Course>();

        // Add Professor to Department
        if (department != null)
            department.addProfessor(this);
    }

    // Getter & Setter
    public Department getDepartment() {
        return department;
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public void setCourses(ArrayList<Course> courses) {
        this.courses = courses;
    }

    // Methods
    public void addCourse(Course course) {
        if (!courses.contains(course))
            courses.add(course);
    }

    public Assignment addAssignment(Course course, String name, LocalDate dueDate, double maxScore) {
        if (courses.contains(course)) {
            // Automatically calls course.addAssignment
            Assignment newAssignment = new Assignment(name, dueDate, maxScore, course);
            return newAssignment;
        }

        // THROW EXCEPTION: PROFESSOR DOES NOT TEACH THIS COURSE
        return null;
    }

    public Assignment addAssignment(Course course) {
        if (courses.contains(course)) {
            int newAssignmentNum = course.getAssignments().size() + 1;

            // Automatically calls course.addAssignment
            Assignment newAssignment = new Assignment("Assignment " + newAssignmentNum, LocalDate.now(), 100.0, course);
            return newAssignment;
        }

        // THROW EXCEPTION: PROFESSOR DOES NOT TEACH THIS COURSE
        return null;
    }

    public void removeAssignment(Course course, Assignment assignment) {
        if (courses.contains(course))
            course.removeAssignment(assignment);

        // THROW EXCEPTION: PROFESSOR DOES NOT TEACH THIS COURSE
    }

    public void addStudent(Course course, Student student) {
        if (courses.contains(course))
            course.addStudent(student);

        // THROW EXCEPTION: PROFESSOR DOES NOT TEACH THIS COURSE
    }

    public void removeStudent(Course course, Student student) {
        if (courses.contains(course))
            course.removeStudent(student);

        // THROW EXCEPTION: PROFESSOR DOES NOT TEACH THIS COURSE
    }

    public void assignGrade(Student student, Assignment assignment, double grade) {
        Course course = assignment.getCourse();
        if (this.courses.contains(course)) {
            ArrayList<StudentAssignment> studentAssignments = student.getAssignments(course);
            for (StudentAssignment a : studentAssignments) {
                if (a.getAssignmentInfo().equals(assignment) && !a.isGraded()) {
                    a.setGrade(grade);
                    a.setGraded(true);
                    System.out.println(
                            "Assigned grade of " + grade + " to " + student.getName() + "'s " + assignment.getName());
                    return;
                }
            }
        }
    }

    // public void addCourse(Course course, Professor professor) {
    // if (!coursesTaught.contains(course)) {
    // coursesTaught.add(course);
    // System.out.println(course.getCourseName() + " has been added to to Professor
    // " + professor.getProfName()
    // + "'s list of courses.");
    // } else {
    // System.out.println("That course already exists in their teaching list.");
    // }
    // }

    // public void removeCourse(Course course, Professor professor) {
    // if (coursesTaught.contains(course)) {
    // coursesTaught.remove(course);
    // System.out.println(course.getCourseName() + " has been removed from Professor
    // " + professor.getProfName()
    // + "'s teaching list.");
    // } else {
    // System.out.println("That course was not found.");
    // }
    // }

    @Override
    public String toString() {
        return "Professor{name=" + this.getName() + ", department=" + this.getDepartment().getName() + "}";
    }
}