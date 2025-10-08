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
      // viewCoursesMenu(professor);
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

  // public static void professorViewCourses() {
  // Scanner sc = new Scanner(System.in);

  // System.out.println("===Professor - View Courses===");
  // System.out.println("Your Courses:");
  // System.out.println("(Display Courses as options)");

  // System.out.println("Enter the option you want:");
  // System.out.println("EXIT: To exit the program");
  // System.out.println("MAIN: To go to the main menu");

  // String option = sc.nextLine();

  // if (option.equalsIgnoreCase("EXIT")) {
  // System.out.println("Goodbye!");
  // return;
  // } else if (option.equalsIgnoreCase("MAIN")) {
  // System.out.println("Back to main menu");
  // mainMenu(student);
  // } else {
  // professorCourseChosen();
  // }
  // }

  // public static void professorCourseChosen() {
  // Scanner sc = new Scanner(System.in);

  // System.out.println("===Professor - Course Chosen===");
  // System.out.println("What do you want to do with this course?");
  // System.out.println("1. View Students");
  // System.out.println("2. View Assignments");
  // System.out.println("EXIT: To exit the program");
  // System.out.println("MAIN: To go to the main menu");

  // String option = sc.nextLine();

  // if (option.equals("1")) {
  // professorViewStudents();
  // } else if (option.equals("2")) {
  // professorViewAssignments();
  // } else if (option.equalsIgnoreCase("EXIT")) {
  // System.out.println("Goodbye!");
  // return;
  // } else if (option.equalsIgnoreCase("MAIN")) {
  // System.out.println("Back to main menu");
  // mainMenu(student);
  // } else {
  // System.out.println("System Error! Please choose again!");
  // professorCourseChosen();
  // }
  // }

  // public static void professorViewStudents() {
  // Scanner sc = new Scanner(System.in);

  // System.out.println("===Professor - View Students===");
  // System.out.println("Here are the students for this course:");
  // System.out.println("(Display Students)");

  // System.out.println("What do you want to do?");
  // System.out.println("1. Add Student");
  // System.out.println("2. Remove Student");
  // System.out.println("EXIT: To exit the program");
  // System.out.println("MAIN: To go to the main menu");

  // String option = sc.nextLine();

  // if (option.equals("1")) {
  // professorAddStudent();
  // } else if (option.equals("2")) {
  // professorRemoveStudent();
  // } else if (option.equalsIgnoreCase("EXIT")) {
  // System.out.println("Goodbye!");
  // return;
  // } else if (option.equalsIgnoreCase("MAIN")) {
  // System.out.println("Back to main menu");
  // mainMenu(student);
  // } else {
  // System.out.println("System Error! Please choose again!");
  // professorViewStudents();
  // }
  // }

  // public static void professorAddStudent() {
  // Scanner sc = new Scanner(System.in);

  // System.out.println("===Professor - Add Student===");
  // System.out.println("Which student do you want to add:");
  // System.out.println("(Display all students NOT currently in the course)");

  // System.out.println("Enter the option you want:");
  // System.out.println("EXIT: To exit the program");
  // System.out.println("MAIN: To go to the main menu");

  // String option = sc.nextLine();
  // if (option.equalsIgnoreCase("EXIT")) {
  // System.out.println("Goodbye!");
  // return;
  // } else if (option.equalsIgnoreCase("MAIN")) {
  // System.out.println("Back to main menu");
  // mainMenu(student);
  // } else {
  // System.out.println("Student added!");
  // }
  // }

  // public static void professorRemoveStudent() {
  // Scanner sc = new Scanner(System.in);

  // System.out.println("===Professor - Remove Student===");
  // System.out.println("Which student do you want to remove:");
  // System.out.println("(Display all students currently in the course)");

  // System.out.println("Enter the option you want:");
  // System.out.println("EXIT: To exit the program");
  // System.out.println("MAIN: To go to the main menu");

  // String option = sc.nextLine();
  // if (option.equalsIgnoreCase("EXIT")) {
  // System.out.println("Goodbye!");
  // } else if (option.equalsIgnoreCase("MAIN")) {
  // System.out.println("Back to main menu");
  // mainMenu(student);
  // } else {
  // System.out.println("Student removed!");
  // }
  // }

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
