package staff.professor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

// Main
import main.Main;

// School
import school.Assignment;
import school.Course;
import school.Department;

// Staff
import staff.StaffMenu;

// Student
import student.Student;

// Exceptions
import java.time.DateTimeException;
import exceptions.AssignmentNotFoundException;
import exceptions.TooManyInstancesException;

public class ProfessorMenus extends StaffMenu {
  public static final boolean ALLOW_MAIN = true;
  public static final boolean ALLOW_BACK = true;
  public static final boolean SHOW_PROMPT = true;

  // Menu 1: Main Menu
  public static void professorMainMenu(Professor professor) {
    // Print Texts
    String[] titles = { "Hi " + professor.getName() + "!", "What do you want to do?" };
    String[] options = { "1. View Courses", "2. View Department" };
    Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, false);

    // Get Option
    String option = Main.getMenuInput();
    boolean shouldContinue = Main.checkMenuOption(option, ALLOW_MAIN);
    if (!shouldContinue)
      return;

    // Validate Input
    boolean isValid = Main.validateInput(option, "int", options.length);
    if (!isValid) {
      professorMainMenu(professor);
      return;
    }

    if (option.equals("1")) {
      viewCoursesMenu(professor);
      return;
    } else if (option.equals("2")) {
      viewDepartmentMenu(professor);
      return;
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    professorMainMenu(professor);
  }

  // Menu 2: View Department
  public static void viewDepartmentMenu(Professor professor) {
    // Print Texts
    Department department = professor.getDepartment();
    String[] titles = { "=== View Department ===", "Here is your department: \n",
        "Department Name: " + department.getName() + "\n",
        "Department Head: " + department.getDepartmentHead().getName() + "\n",
        "Number of Professors: " + department.getProfessors().size() };

    Main.printOptions(titles, null, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

    // Get Option
    String option = Main.getMenuInput();
    boolean shouldContinue = Main.checkMenuOption(option, ALLOW_MAIN);
    if (!shouldContinue)
      return;

    // Check if the program should go back to previous menu
    if (Main.checkBackOption(option)) {
      professorMainMenu(professor);
      return;
    }

    // Validate Input
    boolean isValid = Main.validateInput(option, "string", 0);
    if (!isValid) {
      viewDepartmentMenu(professor);
      return;
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    viewDepartmentMenu(professor);
  }

  public static void viewCoursesMenu(Professor professor) {
    String[] titles = { "=== Professor - View Courses ===", "Here are the courses you're teaching:\n" };
    ArrayList<Course> courses = professor.getCourses();
    int numOfCourses = courses.size();
    String[] options;
    if (numOfCourses > 0) {
      options = new String[numOfCourses];
      Main.addCourseOptions(options, courses);
    } else {
      options = new String[1];
      options[0] = "No courses to manage!";
      Main.printOptions(titles, options, null, false, false, false);

      // Go back to professor main menu
      professorMainMenu(professor);
      return;
    }

    Main.printOptions(titles, options, "What course do you want to manage?", SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

    // Get Option
    String option = Main.getMenuInput();
    boolean shouldContinue = Main.checkMenuOption(option, ALLOW_MAIN);
    if (!shouldContinue)
      return;

    // Check if the program should go back to previous menu
    if (Main.checkBackOption(option)) {
      professorMainMenu(professor);
      return;
    }

    // Validate Input
    boolean isValid = Main.validateInput(option, "int", options.length);
    if (!isValid) {
      viewCoursesMenu(professor);
      return;
    }

    // Send to next menu w/ course chosen
    int courseIndex = Integer.parseInt(option) - 1;
    Course course = courses.get(courseIndex);
    if (course != null) {
      chosenCourseMenu(professor, course);
      return;
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    viewCoursesMenu(professor);
  }

  public static void chosenCourseMenu(Professor professor, Course course) {
    String[] titles = { "=== Professor - Manage Course (" + course.getName() + ") ===",
        "What do you want to do with this course?\n", };
    String[] options = { "1. Manage Students", "2. Manage Assignments" };
    Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

    // Get Option
    String option = Main.getMenuInput();
    boolean shouldContinue = Main.checkMenuOption(option, ALLOW_MAIN);
    if (!shouldContinue)
      return;

    // Check if the program should go back to previous menu
    if (Main.checkBackOption(option)) {
      viewCoursesMenu(professor);
      return;
    }

    // Validate Input
    boolean isValid = Main.validateInput(option, "int", options.length);
    if (!isValid) {
      chosenCourseMenu(professor, course);
      return;
    }

    if (option.equals("1")) {
      courseStudentsMenu(professor, course);
      return;
    } else if (option.equals("2")) {
      courseAssignmentsMenu(professor, course);
      return;
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    chosenCourseMenu(professor, course);
  }

  // --- Student Menus --- //
  public static void courseStudentsMenu(Professor professor, Course course) {
    String[] titles = { "=== Professor - Manage Students (" + course.getName() + ") ===",
        "Here are the students for this course:\n",
        "What do you want to do?" };
    String[] options = { "1. Add a Student", "2. Remove a Student" };

    // Add Students to titles
    ArrayList<Student> students = course.getStudents();
    int numOfStudents = students.size();

    // Add Students to titles
    if (numOfStudents > 0) {
      for (int i = 0; i < numOfStudents; i++) {
        String title = students.get(i).getName() + " (ID: " + students.get(i).getStudentID() + ")";

        titles[1] += Main.formatInfo(i, title, null);
      }
    } else {
      titles[1] = "No students to view for this course!";
    }

    Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

    // Get Option
    String option = Main.getMenuInput();
    boolean shouldContinue = Main.checkMenuOption(option, ALLOW_MAIN);
    if (!shouldContinue)
      return;

    // Check if the program should go back to previous menu
    if (Main.checkBackOption(option)) {
      chosenCourseMenu(professor, course);
      return;
    }

    // Validate Input
    boolean isValid = Main.validateInput(option, "int", options.length);
    if (!isValid) {
      courseStudentsMenu(professor, course);
      return;
    }

    if (option.equals("1")) {
      addStudentMenu(professor, course);
      return;
    } else if (option.equals("2")) {
      removeStudentMenu(professor, course);
      return;
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    courseStudentsMenu(professor, course);
  }

  public static void addStudentMenu(Professor professor, Course course) {
    String[] titles = { "=== Professor - Add Student (" + course.getName() + ") ===",
        "Which student do you want to add:", };
    List<Student> allStudents = Main.university.getStudents();

    // Get all students in the university that are not in the course
    ArrayList<Student> studentsNotInCourse = new ArrayList<Student>();
    for (Student student : allStudents) {
      if (!course.getStudents().contains(student)) {
        studentsNotInCourse.add(student);
      }
    }

    int numOfStudentsNotInCourse = studentsNotInCourse.size();
    String[] options;
    if (numOfStudentsNotInCourse > 0) {
      options = new String[numOfStudentsNotInCourse];
      Main.addStudentOptions(options, studentsNotInCourse);
    } else {
      options = new String[1];
      options[0] = "No students to add!";
      Main.printOptions(titles, options, null, false, false, false);

      // Go back to course students menu
      courseStudentsMenu(professor, course);
      return;
    }

    Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

    // Get Option
    String option = Main.getMenuInput();
    boolean shouldContinue = Main.checkMenuOption(option, ALLOW_MAIN);
    if (!shouldContinue)
      return;

    // Check if the program should go back to previous menu
    if (Main.checkBackOption(option)) {
      courseStudentsMenu(professor, course);
      return;
    }

    // Validate Input
    boolean isValid = Main.validateInput(option, "int", options.length);
    if (!isValid) {
      addStudentMenu(professor, course);
      return;
    }

    // Add student to course
    int studentIndex = Integer.parseInt(option) - 1;
    Student student = studentsNotInCourse.get(studentIndex);
    if (student != null) {
      try {
        professor.addStudent(course, student);
        System.out.println("Student added to course successfully!");
        courseStudentsMenu(professor, course);
        return;
      } catch (TooManyInstancesException e) {
        System.out.println("ERROR: " + e.getMessage());
        student.removeCourse(course);
        courseStudentsMenu(professor, course);
        return;
      }
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    addStudentMenu(professor, course);
  }

  public static void removeStudentMenu(Professor professor, Course course) {
    String[] titles = { "=== Professor - Remove Student (" + course.getName() + ") ===",
        "Which student do you want to remove from this course:\n", };
    ArrayList<Student> students = course.getStudents();
    int numOfStudents = students.size();
    String[] options;
    if (numOfStudents > 0) {
      options = new String[numOfStudents];
      Main.addStudentOptions(options, students);
    } else {
      options = new String[1];
      options[0] = "No students to remove!";
      Main.printOptions(titles, options, null, false, false, false);

      // Go back to course students menu
      courseStudentsMenu(professor, course);
      return;
    }

    Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

    // Get Option
    String option = Main.getMenuInput();
    boolean shouldContinue = Main.checkMenuOption(option, ALLOW_MAIN);
    if (!shouldContinue)
      return;

    // Check if the program should go back to previous menu
    if (Main.checkBackOption(option)) {
      courseStudentsMenu(professor, course);
      return;
    }

    // Validate Input
    boolean isValid = Main.validateInput(option, "int", options.length);
    if (!isValid) {
      removeStudentMenu(professor, course);
      return;
    }

    // Remove student from course
    int studentIndex = Integer.parseInt(option) - 1;
    Student student = students.get(studentIndex);
    if (student != null) {
      professor.removeStudent(course, student);
      System.out.println("Student removed from course successfully!");
      courseStudentsMenu(professor, course);
      return;
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    removeStudentMenu(professor, course);
  }

  // --- Assignment Menus --- //
  public static void courseAssignmentsMenu(Professor professor, Course course) {
    String[] titles = { "=== Professor - Manage Assignments (" + course.getName() + ") ===",
        "Here are the assignments for this course:\n",
        "What do you want to do?" };
    String[] options = { "1. Add a Assignment", "2. Remove a Assignment", "3. Grade a Assignment" };

    // Add Assignments to titles
    ArrayList<Assignment> assignments = course.getAssignments();
    int numOfAssignments = assignments.size();

    // Add assignments to titles
    if (numOfAssignments > 0) {
      for (int i = 0; i < numOfAssignments; i++) {
        String title = assignments.get(i).getName() + " (ID: " + assignments.get(i).getAssignmentID() + ")";
        HashMap<String, String> info = new HashMap<String, String>();
        info.put("Due Date", assignments.get(i).getDueDate().toString());
        info.put("Max Score", Double.toString(assignments.get(i).getMaxScore()));

        titles[1] += Main.formatInfo(i, title, info);
      }
    } else {
      titles[1] = "No assignments to view for this course!";
    }

    Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

    // Get Option
    String option = Main.getMenuInput();
    boolean shouldContinue = Main.checkMenuOption(option, ALLOW_MAIN);
    if (!shouldContinue)
      return;

    // Check if the program should go back to previous menu
    if (Main.checkBackOption(option)) {
      chosenCourseMenu(professor, course);
      return;
    }

    // Validate Input
    boolean isValid = Main.validateInput(option, "int", options.length);
    if (!isValid) {
      courseAssignmentsMenu(professor, course);
      return;
    }

    if (option.equals("1")) {
      createAssignmentNameMenu(professor, course);
      return;
    } else if (option.equals("2")) {
      removeAssignmentMenu(professor, course);
      return;
    } else if (option.equals("3")) {
      selectAssignmentToGradeMenu(professor, course);
      return;
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    courseAssignmentsMenu(professor, course);
  }

  public static void createAssignmentNameMenu(Professor professor, Course course) {
    String[] titles = { "=== Professor - Add Assignment (" + course.getName() + ") ===", };
    Main.printOptions(titles, null, "Enter a name for the assignment", SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

    // Get Option
    String option = Main.getMenuInput();
    boolean shouldContinue = Main.checkMenuOption(option, ALLOW_MAIN);
    if (!shouldContinue)
      return;

    // Check if the program should go back to previous menu
    if (Main.checkBackOption(option)) {
      courseAssignmentsMenu(professor, course);
      return;
    }

    // Validate Input
    boolean isValid = Main.validateInput(option, "string", 0);
    if (!isValid) {
      createAssignmentNameMenu(professor, course);
      return;
    }

    // Validate Assignment Name
    if (option.length() < 3) {
      System.out.println("\nERROR: Assignment name must be at least 3 characters long!");
      createAssignmentNameMenu(professor, course);
      return;
    }

    if (option.length() > 20) {
      System.out.println("\nERROR: Assignment name must be less than 20 characters long!");
      createAssignmentNameMenu(professor, course);
      return;
    }

    // Go to max score menu
    inputMaxScoreMenu(professor, course, option);
  }

  public static void inputMaxScoreMenu(Professor professor, Course course, String assignmentName) {
    String[] titles = { "=== Professor - Add Assignment (" + course.getName() + ") ===",
        "\nAssignment Name: " + assignmentName + "\n" };
    Main.printOptions(titles, null, "Enter a max score (0-100) for the assignment", SHOW_PROMPT, ALLOW_MAIN,
        ALLOW_BACK);

    // Get Option
    String option = Main.getMenuInput();
    boolean shouldContinue = Main.checkMenuOption(option, ALLOW_MAIN);
    if (!shouldContinue)
      return;

    // Check if the program should go back to previous menu
    if (Main.checkBackOption(option)) {
      createAssignmentNameMenu(professor, course);
      return;
    }

    // Validate Input
    boolean isValid = Main.validateInput(option, "string", 0);
    if (!isValid) {
      createAssignmentNameMenu(professor, course);
      return;
    }

    // Validate Max Score
    try {
      double maxScore = Double.parseDouble(option);
      if (maxScore < 0) {
        System.out.println("\nERROR: Max score must be at least 0!");
        inputMaxScoreMenu(professor, course, assignmentName);
        return;
      }

      if (maxScore > 100) {
        System.out.println("\nERROR: Max score must be less than 100!");
        inputMaxScoreMenu(professor, course, assignmentName);
        return;
      }

      // Go to due date menu
      inputDueDateMenu(professor, course, assignmentName, maxScore);
    } catch (NumberFormatException e) {
      System.out.println("\nERROR: Max score must be a number!");
      inputMaxScoreMenu(professor, course, assignmentName);
      return;
    }
  }

  public static void inputDueDateMenu(Professor professor, Course course, String assignmentName, double maxScore) {
    String[] titles = { "=== Professor - Add Assignment (" + course.getName() + ") ===",
        "\nAssignment Name: " + assignmentName,
        "Max Score: " + maxScore + "\n", "The date should be in the format of YYYY-MM-DD and within 60 days." };
    Main.printOptions(titles, null, "Enter a due date for the assignment", SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

    // Get Option
    String option = Main.getMenuInput();
    boolean shouldContinue = Main.checkMenuOption(option, ALLOW_MAIN);
    if (!shouldContinue)
      return;

    // Check if the program should go back to previous menu
    if (Main.checkBackOption(option)) {
      inputMaxScoreMenu(professor, course, assignmentName);
      return;
    }

    // Validate Input
    boolean isValid = Main.validateInput(option, "string", 0);
    if (!isValid) {
      inputMaxScoreMenu(professor, course, assignmentName);
      return;
    }

    // Validate the Due Date format
    if (!option.matches("\\d{4}-\\d{2}-\\d{2}")) {
      System.out.println("\nERROR: Due date must be in the format of YYYY-MM-DD!");
      inputDueDateMenu(professor, course, assignmentName, maxScore);
      return;
    }

    // Validate that the due date is in the future
    LocalDate dueDate;
    try {
      dueDate = LocalDate.parse(option);
      if (dueDate.isBefore(LocalDate.now())) {
        System.out.println("\nERROR: Due date must be in the future!");
        inputDueDateMenu(professor, course, assignmentName, maxScore);
        return;
      }
    } catch (DateTimeException e) {
      System.out.println("\nERROR: Due date must be in the format of YYYY-MM-DD!");
      inputDueDateMenu(professor, course, assignmentName, maxScore);
      return;
    }

    // Validate that the due date is within 60 days
    if (dueDate.isAfter(LocalDate.now().plusDays(60))) {
      System.out.println("\nERROR: Due date must be within 60 days!");
      inputDueDateMenu(professor, course, assignmentName, maxScore);
      return;
    }

    // Add Assignment
    try {
      professor.addAssignment(course, assignmentName, dueDate, maxScore);
      System.out.println("Assignment added successfully!");
      courseAssignmentsMenu(professor, course);
      return;
    } catch (TooManyInstancesException e) {
      System.out.println("ERROR: " + e.getMessage());
      courseAssignmentsMenu(professor, course);
      return;
    }

  }

  public static void removeAssignmentMenu(Professor professor, Course course) {
    String[] titles = { "=== Professor - Remove Assignment (" + course.getName() + ") ===",
        "Which assignment do you want to remove:\n", };
    ArrayList<Assignment> assignments = course.getAssignments();
    int numOfAssignments = assignments.size();
    String[] options;
    if (numOfAssignments > 0) {
      options = new String[numOfAssignments];
      Main.addAssignmentOptions(options, assignments);
    } else {
      options = new String[1];
      options[0] = "No assignments to remove!";
      Main.printOptions(titles, options, null, false, false, false);

      // Go back to course assignments menu
      courseAssignmentsMenu(professor, course);
      return;
    }

    Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

    // Get Option
    String option = Main.getMenuInput();
    boolean shouldContinue = Main.checkMenuOption(option, ALLOW_MAIN);
    if (!shouldContinue)
      return;

    // Check if the program should go back to previous menu
    if (Main.checkBackOption(option)) {
      courseAssignmentsMenu(professor, course);
      return;
    }

    // Validate Input
    boolean isValid = Main.validateInput(option, "int", options.length);
    if (!isValid) {
      removeAssignmentMenu(professor, course);
      return;
    }

    // Remove assignment from course
    int assignmentIndex = Integer.parseInt(option) - 1;
    Assignment assignment = assignments.get(assignmentIndex);
    if (assignment != null) {
      try {
        professor.removeAssignment(course, assignment);
        System.out.println("Assignment removed from course successfully!");
        courseAssignmentsMenu(professor, course);
        return;
      } catch (AssignmentNotFoundException e) {
        System.out.println(e.getMessage());
        removeAssignmentMenu(professor, course);
        return;
      }
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    removeAssignmentMenu(professor, course);
  }

  public static void selectAssignmentToGradeMenu(Professor professor, Course course) {
    String[] titles = { "=== Professor - Grade Assignment (" + course.getName() + ") ===",
        "Which assignment do you want to grade:\n", };

    ArrayList<Assignment> assignments = course.getAssignments();
    int numOfAssignments = assignments.size();
    String[] options;
    if (numOfAssignments > 0) {
      options = new String[numOfAssignments];
      Main.addAssignmentOptions(options, assignments);
    } else {
      options = new String[1];
      options[0] = "No assignments to grade!";
      Main.printOptions(titles, options, null, false, false, false);

      // Go back to course assignments menu
      courseAssignmentsMenu(professor, course);
      return;
    }

    Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

    String input = Main.getMenuInput();
    boolean shouldContinue = Main.checkMenuOption(input, ALLOW_MAIN);
    if (!shouldContinue)
      return;

    // Check if the program should go back to previous menu
    if (Main.checkBackOption(input)) {
      courseAssignmentsMenu(professor, course);
      return;
    }

    // Validate Input
    boolean isValid = Main.validateInput(input, "int", options.length);
    if (!isValid) {
      selectAssignmentToGradeMenu(professor, course);
      return;
    }

    // Grade assignment from course
    int assignmentIndex = Integer.parseInt(input) - 1;
    Assignment assignment = assignments.get(assignmentIndex);
    if (assignment != null) {
      selectStudentToGradeMenu(professor, course, assignment);
      return;
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    selectAssignmentToGradeMenu(professor, course);
  }

  public static void selectStudentToGradeMenu(Professor professor, Course course, Assignment assignment) {
    String[] titles = { "=== Professor - Grade Student's Assignment (" + assignment.getName() + ") ===",
        "Which student's assignment do you want to grade:\n", };

    ArrayList<Student> students;
    try {
      students = course.getNotGradedStudents(assignment);
    } catch (AssignmentNotFoundException e) {
      System.out.println(e.getMessage());
      selectAssignmentToGradeMenu(professor, course);
      return;
    }

    int numOfStudents = students.size();
    String[] options;
    if (numOfStudents > 0) {
      options = new String[numOfStudents];
      Main.addStudentOptions(options, students);
    } else {
      options = new String[1];
      options[0] = "No students to grade!";
      Main.printOptions(titles, options, null, false, false, false);

      // Go back to course assignments menu
      courseAssignmentsMenu(professor, course);
      return;
    }

    Main.printOptions(titles, options, "What student do you want to grade?", SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

    // Get Option
    String input = Main.getMenuInput();
    boolean shouldContinue = Main.checkMenuOption(input, ALLOW_MAIN);
    if (!shouldContinue)
      return;

    // Check if the program should go back to previous menu
    if (Main.checkBackOption(input)) {
      selectAssignmentToGradeMenu(professor, course);
      return;
    }

    // Validate Input
    boolean isValid = Main.validateInput(input, "int", options.length);
    if (!isValid) {
      selectStudentToGradeMenu(professor, course, assignment);
      return;
    }

    // Grade assignment from student
    int studentIndex = Integer.parseInt(input) - 1;
    Student student = students.get(studentIndex);
    if (student != null) {
      inputGradeMenu(professor, assignment, student);
      return;
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    selectStudentToGradeMenu(professor, course, assignment);
  }

  public static void inputGradeMenu(Professor professor, Assignment assignment, Student student) {
    String[] titles = { "=== Professor - Grading " + student.getName() + "'s " + assignment.getName() + " ===",
        "Has the student submitted the assignment: " + (student.checkAssignmentSubmitted(assignment) ? "Yes" : "No"),
        "Input a grade from 0-" + assignment.getMaxScore() + " for this student:\n", };

    Main.printOptions(titles, null, "Input a grade from 0-" + assignment.getMaxScore() + " for this student:",
        SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

    // User Input
    String input = Main.getMenuInput();
    boolean shouldContinue = Main.checkMenuOption(input, ALLOW_MAIN);
    if (!shouldContinue)
      return;

    // Check if the program should go back to previous menu
    if (Main.checkBackOption(input)) {
      selectStudentToGradeMenu(professor, assignment.getCourse(), assignment);
      return;
    }

    // Validate Input
    boolean isValid = Main.validateInput(input, "string", 0);
    if (!isValid) {
      inputGradeMenu(professor, assignment, student);
      return;
    }

    try {
      double grade = Double.parseDouble(input);

      // Grade assignment from course
      if (grade >= 0.0 && grade <= assignment.getMaxScore()) {
        professor.assignGrade(student, assignment, grade);
        selectStudentToGradeMenu(professor, assignment.getCourse(), assignment);
        return;
      }
    } catch (NumberFormatException e) {
      System.out.println("Please input a valid value!");
      inputGradeMenu(professor, assignment, student);
      return;
    }

    System.out.println("Please input a grade from 0-" + assignment.getMaxScore());
    inputGradeMenu(professor, assignment, student);
  }
}
