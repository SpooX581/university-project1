import java.util.ArrayList;
import java.util.UUID;

public class Course {
    private UUID courseID;
    private String courseName;
    private Professor professor;
    private ArrayList<Student> students;
    private ArrayList<Assignment> assignments;

    Course(String courseName, Professor professor) {
        this.courseID = UUID.randomUUID();
        this.courseName = courseName;
        this.professor = professor;
        this.students = new ArrayList<Student>();
        this.assignments = new ArrayList<Assignment>();
    }

    // Course ID
    public UUID getCourseID() {
        return courseID;
    }

    // Course Name
    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    // Professor
    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    // Students
    public ArrayList<Student> getStudents() {
        return students;
    }

    public void setStudents(ArrayList<Student> students) {
        this.students = students;
    }

    public void addStudent(Student student) {
        if (!students.contains(student)) {
            // Add student to Students
            students.add(student);

            // Add this course to Student's Courses
            student.enrollCourse(this);
        }
    }

    public void removeStudent(Student student) {
        if (students.contains(student)) {
            // Remove Student
            students.remove(student);

            // Remove this course from Student's Courses
            student.dropCourse(this);
        }
    }

    // Assignments
    public ArrayList<Assignment> getAssignments() {
        return assignments;
    }

    public void setAssignments(ArrayList<Assignment> assignments) {
        this.assignments = assignments;
    }

    @Override
    public String toString() {
        return "Course Name: " + courseName +
                "\nProfessor: " + professor.getName() +
                "\nStudents: " + students +
                "\nAssignments: " + assignments;
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof Course) {
            Course otherCourse = (Course) other;
            if (this.courseID.equals(otherCourse.getCourseID()))
                return true;
        }

        return false;
    }

}
