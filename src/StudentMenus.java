import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;

public class StudentMenus {
  // Helper Methods
  private static String getAssignmentsTitle(Student student, Course courseFilter, LocalDate dueDateFilter) {
    return "Here are all your assignments" + (courseFilter != null ? " for " + courseFilter.getName() : "")
        + (dueDateFilter != null
            ? " due on " + dueDateFilter.format(DateTimeFormatter.ofPattern("MM/dd/yyyy")) + " "
            : "")
        + ":\n";
  }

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
      viewAssignmentsMenu(student, null, null, null);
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
  public static void viewAssignmentsMenu(Student student, ArrayList<StudentAssignment> filteredAssignments,
      Course courseFilter, LocalDate dueDateFilter) {
    ArrayList<StudentAssignment> assignments = filteredAssignments != null ? filteredAssignments
        : student.getAssignments();
    int numOfAssignments = assignments.size();
    String[] titles = { "=== View Assignments ===",
        getAssignmentsTitle(student, courseFilter, dueDateFilter),
        "What do you want to do? \n", };

    // Add assignments to titles
    if (numOfAssignments > 0) {
      for (int i = 0; i < numOfAssignments; i++) {
        StudentAssignment assignment = assignments.get(i);
        Assignment assignmentInfo = assignment.getAssignmentInfo();
        String title = assignmentInfo.getName();
        HashMap<String, String> info = new HashMap<String, String>();

        // Add assignment info
        info.put("Submitted", assignment.isSubmitted() ? "Yes" : "No");
        info.put("Graded", assignment.isGraded() ? "Yes" : "No");
        info.put("Grade", assignment.getGrade() * assignmentInfo.getMaxScore() + " / " + assignmentInfo.getMaxScore());
        info.put("Due Date",
            assignmentInfo.getDueDate().format(DateTimeFormatter.ofPattern("MM/dd/yyyy")));

        titles[1] += Main.formatInfo(i, title, info);
      }
    } else {
      titles[1] = "No assignments to view!";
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
      viewAssignmentsMenu(student, assignments, courseFilter, dueDateFilter);
      return;
    }

    if (option.equals("1")) {
      completeAssignmentMenu(student, assignments, courseFilter, dueDateFilter);
      return;
    } else if (option.equals("2")) {
      filterAssignmentsOptionsMenu(student);
      return;
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    viewAssignmentsMenu(student, assignments, courseFilter, dueDateFilter);
  }

  // Menu 5: Student - Complete Assignment
  public static void completeAssignmentMenu(Student student, ArrayList<StudentAssignment> filteredAssignments,
      Course courseFilter, LocalDate dueDateFilter) {
    ArrayList<StudentAssignment> assignments;
    if (filteredAssignments == null) {
      assignments = student.getAssignments(true);
    } else {
      assignments = new ArrayList<StudentAssignment>();
      for (StudentAssignment assignment : filteredAssignments) {
        if (!assignment.isSubmitted()) {
          assignments.add(assignment);
        }
      }
    }

    int numOfAssignments = assignments.size();
    String[] titles = { "=== Complete an Assignment ===",
        getAssignmentsTitle(student, courseFilter, dueDateFilter),
    };
    String[] options;

    // Add assignments to options
    if (numOfAssignments > 0) {
      options = new String[numOfAssignments];
      // Add assignments to titles
      for (int i = 0; i < numOfAssignments; i++) {
        StudentAssignment assignment = assignments.get(i);
        Assignment assignmentInfo = assignment.getAssignmentInfo();
        Course course = assignmentInfo.getCourse();
        options[i] = ((i + 1) + ". " + course.getName() + ": " + assignmentInfo.getName()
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
      completeAssignmentMenu(student, assignments, courseFilter, dueDateFilter);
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

        viewAssignmentsMenu(student, assignments, courseFilter, dueDateFilter);
        return;
      }
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    completeAssignmentMenu(student, assignments, courseFilter, dueDateFilter);
  }

  public static void filterAssignmentsOptionsMenu(Student student) {
    String[] titles = { "=== Filter Assignments ===", "How do you want to filter your assignments?" };
    String[] options = { "1. By Course", "2. By Due Date", "3. Clear Filters" };
    Main.printOptions(titles, options, Main.MAIN_PROMPT);

    // Get Option
    String option = Main.sc.nextLine();
    boolean shouldContinue = Main.checkMenuOption(option, true);
    if (!shouldContinue)
      return;

    // Validate Input
    boolean isValid = Main.validateInput(option, "int", options.length);
    if (!isValid) {
      filterAssignmentsOptionsMenu(student);
      return;
    }

    if (option.equals("1")) {
      filterAssignmentsByCourseMenu(student);
      return;
    } else if (option.equals("2")) {
      // filterAssignmentsByDueDateMenu(student);
      return;
    } else if (option.equals("3")) {
      viewAssignmentsMenu(student, null, null, null);
      return;
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    filterAssignmentsOptionsMenu(student);
  }

  // Menu 6: Student - Filter Assignments by Course
  public static void filterAssignmentsByCourseMenu(Student student) {
    String[] titles = { "=== Filter Assignments by Course ===", "Here are all your courses:\n" };
    ArrayList<Course> courses = student.getCourses();
    int numOfCourses = courses.size();
    String[] options;

    // Add Courses to options
    if (numOfCourses > 0) {
      options = new String[numOfCourses];
      for (int i = 0; i < numOfCourses; i++) {
        Course course = courses.get(i);
        options[i] = ((i + 1) + ". " + course.getName());
      }
    } else {
      options = new String[1];
      options[0] = "No courses to filter by!";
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
      filterAssignmentsByCourseMenu(student);
      return;
    }

    // Filter Assignments by Course
    if (numOfCourses > 0) {
      int courseIndex = Integer.parseInt(option) - 1;
      Course course = courses.get(courseIndex);
      if (course != null) {
        viewAssignmentsMenu(student, student.getAssignments(course), course, null);
        return;
      }
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    filterAssignmentsByCourseMenu(student);
  }

}
