import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ProfessorMenus extends StaffMenu {
  public static void professorMainMenu(Professor professor) {
    // Print Texts
    String[] titles = { "Hi " + professor.getName() + "!", "What do you want to do?" };
    String[] options = { "1. View Courses", "2. View Department" };
    Main.printOptions(titles, options, Main.MAIN_PROMPT);

    // Get Option
    String option = Main.sc.nextLine();
    boolean shouldContinue = Main.checkMenuOption(option, true);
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
    String[] titles = { "=== View Department ===", "Here is your department: \n", };
    Department department = professor.getDepartment();
    titles[1] += ("Name: " + department.getName() + "\n");

    // ADD MORE DEPARTMENT INFO LATER

    Main.printOptions(titles, null, Main.MAIN_PROMPT);

    // Get Option
    String option = Main.sc.nextLine();
    boolean shouldContinue = Main.checkMenuOption(option, true);
    if (!shouldContinue)
      return;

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
    String[] titles = { "=== Professor - View Courses ===", "Here are the courses you're teaching:\n",
        "What course do you want to manage?" };
    ArrayList<Course> courses = professor.getCourses();
    int numOfCourses = courses.size();
    String[] options;
    if (numOfCourses > 0) {
      options = new String[numOfCourses];
      for (int i = 0; i < numOfCourses; i++) {
        options[i] = ((i + 1) + ". " + courses.get(i).getName());
      }
    } else {
      options = new String[1];
      options[0] = "No courses to manage!";
    }

    Main.printOptions(titles, options, Main.MAIN_PROMPT);

    // Get Option
    String option = Main.sc.nextLine();
    boolean shouldContinue = Main.checkMenuOption(option, true);
    if (!shouldContinue)
      return;

    // Validate Input
    boolean isValid = Main.validateInput(option, "int", options.length);
    if (!isValid) {
      viewCoursesMenu(professor);
      return;
    }

    // Send to next menu w/ course chosen
    if (numOfCourses > 0) {
      int courseIndex = Integer.parseInt(option) - 1;
      Course course = courses.get(courseIndex);
      if (course != null) {
        chosenCourseMenu(professor, course);
        return;
      }
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    viewCoursesMenu(professor);
  }

  public static void chosenCourseMenu(Professor professor, Course course) {
    String[] titles = { "=== Professor - Manage Course (" + course.getName() + ") ===",
        "What do you want to do with this course?\n", };
    String[] options = { "1. Manage Students", "2. Manage Assignments" };
    Main.printOptions(titles, options, Main.MAIN_PROMPT);

    // Get Option
    String option = Main.sc.nextLine();
    boolean shouldContinue = Main.checkMenuOption(option, true);
    if (!shouldContinue)
      return;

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
      // courseAssignmentsMenu(professor, course);
      return;
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    chosenCourseMenu(professor, course);
  }

  public static void courseStudentsMenu(Professor professor, Course course) {
    String[] titles = { "=== Professor - Manage Students (" + course.getName() + ") ===",
        "Here are the students for this course:\n",
        "What do you want to do?" };
    String[] options = { "1. Add a Student", "2. Remove a Student" };

    // Add Students to titles
    ArrayList<Student> students = course.getStudents();
    int numOfStudents = students.size();

    // Add assignments to titles
    if (numOfStudents > 0) {
      for (int i = 0; i < numOfStudents; i++) {
        String title = students.get(i).getName() + " (ID: " + students.get(i).getStudentID() + ")";

        titles[1] += Main.formatInfo(i, title, null);
      }
    } else {
      titles[1] = "No students to view!";
    }

    Main.printOptions(titles, options, Main.MAIN_PROMPT);

    // Get Option
    String option = Main.sc.nextLine();
    boolean shouldContinue = Main.checkMenuOption(option, true);
    if (!shouldContinue)
      return;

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
      for (int i = 0; i < numOfStudentsNotInCourse; i++) {
        options[i] = ((i + 1) + ". " + studentsNotInCourse.get(i).getName());
      }
    } else {
      options = new String[1];
      options[0] = "No students to add!";
    }

    Main.printOptions(titles, options, Main.MAIN_PROMPT);

    // Get Option
    String option = Main.sc.nextLine();
    boolean shouldContinue = Main.checkMenuOption(option, true);
    if (!shouldContinue)
      return;

    // Validate Input
    boolean isValid = Main.validateInput(option, "int", options.length);
    if (!isValid) {
      addStudentMenu(professor, course);
      return;
    }

    // Add student to course
    if (numOfStudentsNotInCourse > 0) {
      int studentIndex = Integer.parseInt(option) - 1;
      Student student = studentsNotInCourse.get(studentIndex);
      if (student != null) {
        professor.addStudent(course, student);
        System.out.println("Student added to course successfully!");
        courseStudentsMenu(professor, course);
        return;
      }
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    addStudentMenu(professor, course);
  }

  public static void removeStudentMenu(Professor professor, Course course) {
    String[] titles = { "=== Professor - Remove Student (" + course.getName() + ") ===",
        "Which student do you want to remove:\n", };
    ArrayList<Student> students = course.getStudents();
    int numOfStudents = students.size();
    String[] options;
    if (numOfStudents > 0) {
      options = new String[numOfStudents];
      for (int i = 0; i < numOfStudents; i++) {
        options[i] = ((i + 1) + ". " + students.get(i).getName());
      }
    } else {
      options = new String[1];
      options[0] = "No students to remove!";
    }

    Main.printOptions(titles, options, Main.MAIN_PROMPT);

    // Get Option
    String option = Main.sc.nextLine();
    boolean shouldContinue = Main.checkMenuOption(option, true);
    if (!shouldContinue)
      return;

    // Validate Input
    boolean isValid = Main.validateInput(option, "int", options.length);
    if (!isValid) {
      removeStudentMenu(professor, course);
      return;
    }

    // Remove student from course
    if (numOfStudents > 0) {
      int studentIndex = Integer.parseInt(option) - 1;
      Student student = students.get(studentIndex);
      if (student != null) {
        professor.removeStudent(course, student);
        System.out.println("Student removed from course successfully!");
        courseStudentsMenu(professor, course);
        return;
      }
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    removeStudentMenu(professor, course);
  }

  // public static void professorViewAssignments() {
  // Scanner sc = new Scanner(System.in);

  // System.out.println("===Professor - View Assignments===");
  // System.out.println("Here are the assignments for this course:");
  // System.out.println("(Display Assignments)");

  // System.out.println("What do you want to do?");
  // System.out.println("1. Add Assignment");
  // System.out.println("2. Remove Assignment");
  // System.out.println("3. Grade Assignment");
  // System.out.println("EXIT: To exit the program");
  // System.out.println("MAIN: To go to the main menu");

  // String option = sc.nextLine();

  // if (option.equals("1")) {
  // professorAddAssignmentPart1();
  // } else if (option.equals("2")) {
  // professorRemoveAssignment();
  // } else if (option.equals("3")) {
  // professorGradeAssignmentPart1();
  // } else if (option.equalsIgnoreCase("EXIT")) {
  // System.out.println("Goodbye!");
  // } else if (option.equalsIgnoreCase("MAIN")) {
  // System.out.println("Back to main menu");
  // mainMenu(student);
  // } else {
  // System.out.println("System Error! Please choose again!");
  // professorViewAssignments();
  // }
  // }

  // public static void professorAddAssignmentPart1() {
  // Scanner sc = new Scanner(System.in);

  // System.out.println("===Professor - Add Assignment (Part 1)===");
  // System.out.println("Enter the name of the assignment:");
  // System.out.println("EXIT: To exit the program");
  // System.out.println("MAIN: To go to the main menu");

  // String input = sc.nextLine();
  // if (input.equalsIgnoreCase("EXIT")) {
  // System.out.println("Goodbye!");
  // return;
  // } else if (input.equalsIgnoreCase("MAIN")) {
  // System.out.println("Back to main menu");
  // mainMenu(student);
  // } else {
  // System.out.println("Assignment name set: " + input);
  // professorAddAssignmentPart2();
  // }
  // }

  // public static void professorAddAssignmentPart2() {
  // Scanner sc = new Scanner(System.in);

  // System.out.println("===Professor - Add Assignment (Part 2)===");
  // System.out.println("Enter the due date:");
  // System.out.println("EXIT: To exit the program");
  // System.out.println("MAIN: To go to the main menu");

  // String input = sc.nextLine();
  // if (input.equalsIgnoreCase("EXIT")) {
  // System.out.println("Goodbye!");
  // return;
  // } else if (input.equalsIgnoreCase("MAIN")) {
  // System.out.println("Back to main menu");
  // mainMenu(student);
  // } else {
  // System.out.println("Assignment due date set: " + input);
  // System.out.println("Assignment added successfully!");
  // }
  // }

  // public static void professorRemoveAssignment() {
  // Scanner sc = new Scanner(System.in);

  // System.out.println("===Professor - Remove Assignment===");
  // System.out.println("Which assignment do you want to remove:");
  // System.out.println("(Display all the assignments for this course)");

  // String input = sc.nextLine();
  // if (input.equalsIgnoreCase("EXIT")) {
  // System.out.println("Goodbye!");
  // return;
  // } else if (input.equalsIgnoreCase("MAIN")) {
  // System.out.println("Back to main menu");
  // mainMenu(student);
  // } else {
  // System.out.println("Assignment removed!");
  // }
  // }

  // public static void professorGradeAssignmentPart1() {
  // Scanner sc = new Scanner(System.in);

  // System.out.println("===Professor - Grade Assignment (Part 1)===");
  // System.out.println("Which assignment do you want to grade:");
  // System.out.println("(Display all the NOT graded assignments for this
  // course)");

  // String input = sc.nextLine();
  // if (input.equalsIgnoreCase("EXIT")) {
  // System.out.println("Goodbye!");
  // return;
  // } else if (input.equalsIgnoreCase("MAIN")) {
  // System.out.println("Back to main menu");
  // mainMenu(student);
  // } else {
  // System.out.println("Assignment chosen: " + input);
  // professorGradeAssignmentPart2();
  // }
  // }

  // public static void professorGradeAssignmentPart2() {
  // Scanner sc = new Scanner(System.in);

  // System.out.println("===Professor - Grade Assignment (Part 2)===");
  // System.out.println("Here are the results of the grading:");
  // System.out.println("(Display all the students with their grade for this
  // assignment)");

  // System.out.println("Enter the option you want:");
  // System.out.println("EXIT: To exit the program");
  // System.out.println("MAIN: To go to the main menu");

  // String input = sc.nextLine();
  // if (input.equalsIgnoreCase("EXIT")) {
  // System.out.println("Goodbye!");
  // return;
  // } else if (input.equalsIgnoreCase("MAIN")) {
  // System.out.println("Back to main menu");
  // mainMenu(student);
  // } else {
  // System.out.println("Grades recorded!");
  // }
  // }
}
