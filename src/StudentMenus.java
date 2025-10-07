
public class StudentMenus {
  // Menu 2: Student Log in
  public static void studentLogin() {
    // Print Texts
    String[] titles = { "===Student Log in===" };
    Main.printOptions(titles, null, "Enter your 9-digit Student ID (or EXIT to exit program): ");

    // Get Option
    String studentId = Main.sc.nextLine();

    // Check if the program should exit
    boolean shouldContinue = Main.checkMenuOption(studentId, false);
    if (!shouldContinue)
      return;

    // Validate Input
    boolean isValid = Main.validateInput(studentId, "string", 0);
    if (!isValid) {
      System.out.println("ERROR: Please enter a valid Student ID!");
      studentLogin();
      return;
    }

    // Check if Student ID is 9 digits
    if (studentId.length() != 9) {
      System.out.println("ERROR: Student ID must be 9 digits!");
      studentLogin();
      return;
    }

    // Check Student ID
    Student student = Main.university.checkStudentID(studentId);
    if (student != null) {
      System.out.println("Login successful!");
      System.out.println("Student: " + studentId);
      studentMainMenu(student);
      return;
    }

    System.out.println("ERROR: Student ID not found, please try again!");
    studentLogin();
  }

  // Menu 3: Student Main Menu
  public static void studentMainMenu(Student student) {
    // Print Texts
    String[] titles = { "Hi " + student.getName() + "!", "What do you want to do?" };
    String[] options = { "1. View Assignments", "2. View Courses", "3. View Schedule" };
    Main.printOptions(titles, options, Main.MAIN_PROMPT);

    // Get Option
    String option = Main.sc.nextLine();
    boolean shouldContinue = Main.checkMenuOption(option, true);
    if (!shouldContinue)
      return;

    // Validate Input
    boolean isValid = Main.validateInput(option, "int", options.length);
    if (!isValid) {
      System.out.println(Main.DEFAULT_ERROR_PROMPT);
      studentMainMenu(student);
      return;
    }

    if (option.equals("1")) {
      // viewAssignments(student);
    } else if (option.equals("2")) {
      // viewCourses(student);
    } else if (option.equals("3")) {
      // viewSchedule(student);
    } else {
      System.out.println(Main.DEFAULT_ERROR_PROMPT);
      studentMainMenu(student);
    }
  }

  // Menu 4: Student - View Assignments
  // public static void viewAssignments(Student student) {
  // for (Course course : student.getCourses()) {
  // System.out.println("Course: " + course.getCourseName());
  // for (Assignment assignment : course.getAssignments()) {
  // System.out.println(" - " + assignment.getAssignmentName() + ": " +
  // assignment.getDescription()
  // + " (Due: " + assignment.getDueDate() + ")");
  // }
  // }

  // String[] texts = { "===View Assignments===", "Here are all your assignments:
  // ", "What do you want to do?",
  // "1. Complete an Assignment", "2. Filter Assignments", MAIN_PROMPT };
  // printOptions(texts);

  // String option = sc.nextLine();

  // if (option.equals("1")) {
  // // completeAssignment(sc, student);
  // } else if (option.equals("2")) {
  // // filterAssignments(sc, student);
  // } else if (option.equalsIgnoreCase("MAIN")) {
  // System.out.println("Back to main menu");
  // mainMenu();
  // } else if (option.equalsIgnoreCase("EXIT")) {
  // System.out.println("Goodbye!");
  // } else {
  // System.out.println("System Error! Please choose again!");
  // viewAssignments(student);
  // }
  // }

  // Menu 5: Student - Complete Assignment
}
