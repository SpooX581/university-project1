import java.util.ArrayList;

public class StudentMenus {
  // Menu 2: Student Log in
  public static void studentLoginMenu() {
    // Print Texts
    String[] titles = { "=== Student Login ===" };
    Main.printOptions(titles, null, "Enter your 9-digit Student ID (EXIT to exit program): ");

    // Get Option
    String studentID = Main.sc.nextLine();

    // Check if the program should exit
    boolean shouldContinue = Main.checkMenuOption(studentID, false);
    if (!shouldContinue)
      return;

    // Validate Input
    boolean isValid = Main.validateInput(studentID, "string", 0);
    if (!isValid) {
      studentLoginMenu();
      return;
    }

    // Check if Student ID is 9 digits
    if (studentID.length() != 9) {
      System.out.println("ERROR: Student ID must be 9 digits!");
      studentLoginMenu();
      return;
    }

    // Check Student ID
    Student student = Main.university.checkStudentID(studentID);
    if (student != null) {
      System.out.println("Login successful!");
      System.out.println("Student - Name: " + student.getName() + " - Student ID: " + studentID);
      studentMainMenu(student);
      return;
    }

    System.out.println("ERROR: Student ID not found, please try again!");
    studentLoginMenu();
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
      studentMainMenu(student);
      return;
    }

    if (option.equals("1")) {
      viewAssignmentsMenu(student);
      return;
    } else if (option.equals("2")) {
      // viewCourses(student);
      return;
    } else if (option.equals("3")) {
      // viewSchedule(student);
      return;
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    studentMainMenu(student);
  }

  // Menu 4: Student - View Assignments
  public static void viewAssignmentsMenu(Student student) {
    ArrayList<StudentAssignment> assignments = student.getAssignments();
    String[] titles = { "=== View Assignments ===", "Here are all your assignments:", "What do you want to do? \n", };

    // Add assignments to titles
    for (StudentAssignment assignment : assignments) {
      Assignment assignmentInfo = assignment.getAssignmentInfo();
      Course course = assignmentInfo.getCourse();
      titles[1] += ("\n (" + course.getName() + "): " + assignmentInfo.getName() + "\n - Submitted: "
          + assignment.isSubmitted() + "\n - Grade: " + assignment.getGrade() + "\n - Due Date: "
          + assignmentInfo.getDueDate() + "\n");
    }

    String[] options = { "1. Complete an Assignment", "2. Filter Assignments", };
    Main.printOptions(titles, options, Main.MAIN_PROMPT);

    // Get Option
    String option = Main.sc.nextLine();
    boolean shouldContinue = Main.checkMenuOption(option, true);
    if (!shouldContinue)
      return;

    // Validate Input
    boolean isValid = Main.validateInput(option, "int", options.length);
    if (!isValid) {
      viewAssignmentsMenu(student);
      return;
    }

    if (option.equals("1")) {
      completeAssignmentMenu(student);
      return;
    } else if (option.equals("2")) {
      // filterAssignments(sc, student);
      return;
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    viewAssignmentsMenu(student);
  }

  // Menu 5: Student - Complete Assignment
  public static void completeAssignmentMenu(Student student) {
    ArrayList<StudentAssignment> assignments = student.getAssignments(true);
    int numOfAssignments = assignments.size();
    String[] titles = { "=== Complete an Assignment ===", "Which Assignment do you want to complete? \n" };
    String[] options;

    if (numOfAssignments > 0) {
      options = new String[numOfAssignments];
      // Add assignments to titles
      for (int i = 0; i < numOfAssignments; i++) {
        StudentAssignment assignment = assignments.get(i);
        Assignment assignmentInfo = assignment.getAssignmentInfo();
        Course course = assignmentInfo.getCourse();
        options[i] = ("\n" + (i + 1) + ". " + course.getName() + ": " + assignmentInfo.getName()
            + "\n - Due Date: " + assignmentInfo.getDueDate());
      }
    } else {
      options = new String[1];
      options[0] = "No assignments to complete!";
    }

    Main.printOptions(titles, options, Main.MAIN_PROMPT);

    // Get Option
    String option = Main.sc.nextLine();
    boolean shouldContinue = Main.checkMenuOption(option, true);
    if (!shouldContinue)
      return;

    // Validate Input
    boolean isValid = Main.validateInput(option, numOfAssignments > 0 ? "int" : "string", options.length);
    if (!isValid) {
      completeAssignmentMenu(student);
      return;
    }

    // Submit Assignment
    if (numOfAssignments > 0) {
      int assignmentIndex = Integer.parseInt(option) - 1;
      StudentAssignment submittedAssignment = assignments.get(assignmentIndex);
      if (submittedAssignment != null) {
        student.completeAssignment(submittedAssignment);

        // Print Success Message
        Assignment submittedAssignmentInfo = submittedAssignment.getAssignmentInfo();
        Course submittedAssignmentCourse = submittedAssignmentInfo.getCourse();
        System.out.println("\n(" + submittedAssignmentCourse.getName() + "): " + submittedAssignmentInfo.getName()
            + " submitted successfully!");

        viewAssignmentsMenu(student);
        return;
      }
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    completeAssignmentMenu(student);
  }

  // public static void filterAssignments(Student student) {
  // Scanner sc = new Scanner(System.in);

  // System.out.println("=== Filter Assignments ===");
  // System.out.println("How do you want to filter your assignments?");
  // System.out.println("1. By Course");
  // System.out.println("2. By Due Date");
  // System.out.println("MAIN: To go to the main menu");
  // System.out.println("EXIT: To exit the program");

  // String option = sc.nextLine();

  // if (option.equals("1")) {
  // System.out.println("Enter course name: ");
  // String courseName = sc.nextLine();
  // student.enrollCourse(courseName);
  // System.out.println(courseName + "has been enrolled!");
  // } else if (choice == 2) {
  // System.out.println("Enter course name: ");
  // String courseName = sc.nextLine();
  // student.enrollCourse(courseName);

  // for (Course course : student.getCourses()) {
  // for (Assignment assignment : course.getAssignments()) {
  // System.out.println("- " + assignment.getTitle());
  // System.out.println("Due: " + assignment.getDueDate());
  // }
  // }
  // filterAssignmentsMenu8(student);
  // } else if (option.equalsIgnoreCase("MAIN")) {
  // System.out.println("Back to main menu");
  // mainMenu(student);
  // } else if (option.equalsIgnoreCase("EXIT")) {
  // System.out.println("Goodbye!");
  // return;
  // } else {
  // System.out.println("System Error! Please choose again!");
  // filterAssignments(student);
  // }
  // }

  // public static void filterAssignmentsMenu8(Student student) {
  // Scanner sc = new Scanner(System.in);

  // System.out.println("What do you want to do?");
  // System.out.println("1. View All Assignments");
  // System.out.println("2. Complete an Assignment");
  // System.out.println("MAIN: To go to the main menu");
  // System.out.println("EXIT: To exit the program");

  // String option = sc.nextLine();

  // if (option.equals("1")) {
  // viewAssignments(student);
  // } else if (option.equals("2")) {
  // completeAssignment(student);
  // } else if (option.equalsIgnoreCase("MAIN")) {
  // System.out.println("Back to main menu");
  // mainMenu(student);
  // } else if (option.equalsIgnoreCase("EXIT")) {
  // System.out.println("Goodbye!");
  // return;
  // } else {
  // System.out.println("System Error! Please choose again!");
  // filterAssignmentsMenu8(student);
  // }
  // }
}
