import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;

public class StudentMenus {
  // Helper Methods
  private static String getAssignmentsTitle(Student student, Course courseFilter, LocalDate dueDateFilter,
      Boolean sortByDueDate) {
    return "Here are all your assignments" + (courseFilter != null ? " for " + courseFilter.getName() : "")
        + (dueDateFilter != null
            ? " due on " + dueDateFilter.format(DateTimeFormatter.ofPattern("MM/dd/yyyy")) + " "
            : "")
        + (sortByDueDate ? " sorted by nearest due date" : "")
        + ":\n";
  }

  // Menu 2: Student Log in
  public static void studentLoginMenu() {
    // Print Texts
    String[] titles = { "=== Student Login ===" };
    Main.printOptions(titles, null, "Enter your 9-digit Student ID (MAIN to go to main menu, EXIT to exit program): ");

    // Get Option
    String studentID = Main.sc.next();

    // Check if the program should exit
    boolean shouldContinue = Main.checkMenuOption(studentID, true);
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
    String[] titles = { "Hi " + student.getName() + "!",
        "\n - Student ID: " + student.getStudentID(), " - GPA: " + student.calculateGPA(),
        " - # of Courses: " + student.getCourses().size(),
        " - # of Assignments to submit: " + student.getAssignments(true).size(),
        " - # of Assignments submitted: " + student.getAssignments(false).size(),
        " - # of Assignments graded: " + student.getGradedAssignments().size(), "\nWhat do you want to do?" };
    String[] options = { "1. View Assignments", "2. View Courses" };
    Main.printOptions(titles, options, Main.MAIN_PROMPT);

    // Get Option
    String option = Main.sc.next();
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
      viewAssignmentsMenu(student, null, null, null, false);
      return;
    } else if (option.equals("2")) {
      // viewCoursesMenu(student);
      return;
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    studentMainMenu(student);
  }

  // Menu 4: Student - View Assignments
  public static void viewAssignmentsMenu(Student student, ArrayList<StudentAssignment> filteredAssignments,
      Course courseFilter, LocalDate dueDateFilter, Boolean sortByDueDate) {
    ArrayList<StudentAssignment> assignments = filteredAssignments != null ? filteredAssignments
        : student.getAssignments();
    int numOfAssignments = assignments.size();
    String[] titles = { "=== View Assignments ===",
        getAssignmentsTitle(student, courseFilter, dueDateFilter, sortByDueDate),
        "What do you want to do? \n", };

    // Add assignments to titles
    if (numOfAssignments > 0) {
      for (int i = 0; i < numOfAssignments; i++) {
        StudentAssignment assignment = assignments.get(i);
        Assignment assignmentInfo = assignment.getAssignmentInfo();
        String title = assignmentInfo.getName() + " (" + assignmentInfo.getCourse().getName() + ")";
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

    String[] options = { "1. Complete an Assignment", "2. Filter/Sort Assignments", };
    Main.printOptions(titles, options, Main.MAIN_PROMPT);

    // Get Option
    String option = Main.sc.next();
    boolean shouldContinue = Main.checkMenuOption(option, true);
    if (!shouldContinue)
      return;

    // Validate Input
    boolean isValid = Main.validateInput(option, "int", options.length);
    if (!isValid) {
      viewAssignmentsMenu(student, assignments, courseFilter, dueDateFilter, sortByDueDate);
      return;
    }

    if (option.equals("1")) {
      completeAssignmentMenu(student, assignments, courseFilter, dueDateFilter, sortByDueDate);
      return;
    } else if (option.equals("2")) {
      filterAssignmentsOptionsMenu(student);
      return;
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    viewAssignmentsMenu(student, assignments, courseFilter, dueDateFilter, sortByDueDate);
  }

  // Menu 5: Student - Complete Assignment
  public static void completeAssignmentMenu(Student student, ArrayList<StudentAssignment> filteredAssignments,
      Course courseFilter, LocalDate dueDateFilter, Boolean sortByDueDate) {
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
        getAssignmentsTitle(student, courseFilter, dueDateFilter, sortByDueDate),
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
    String option = Main.sc.next();
    boolean shouldContinue = Main.checkMenuOption(option, true);
    if (!shouldContinue)
      return;

    // Validate Input
    boolean isValid = Main.validateInput(option, numOfAssignments > 0 ? "int" : "string", options.length);
    if (!isValid) {
      completeAssignmentMenu(student, assignments, courseFilter, dueDateFilter, sortByDueDate);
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

        viewAssignmentsMenu(student, assignments, courseFilter, dueDateFilter, sortByDueDate);
        return;
      }
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    completeAssignmentMenu(student, assignments, courseFilter, dueDateFilter, sortByDueDate);
  }

  // Menu 6: Student - Filter Assignments
  public static void filterAssignmentsOptionsMenu(Student student) {
    String[] titles = { "=== Filter/Sort Assignments ===", "How do you want to filter/sort your assignments?" };
    String[] options = { "1. By Course", "2. By Nearest Due Date", "3. Clear Filters" };
    Main.printOptions(titles, options, Main.MAIN_PROMPT);

    // Get Option
    String option = Main.sc.next();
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
      viewAssignmentsMenu(student, student.getAssignmentsSortedByDueDate(), null, null, true);
      return;
    } else if (option.equals("3")) {
      viewAssignmentsMenu(student, null, null, null, false);
      return;
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    filterAssignmentsOptionsMenu(student);
  }

  // Menu 7: Student - Filter Assignments by Course
  public static void filterAssignmentsByCourseMenu(Student student) {
    String[] titles = { "=== Filter Assignments by Course ===", "Here are all your courses:\n" };
    ArrayList<Course> courses = student.getCourses();
    int numOfCourses = courses.size();
    String[] options;

    // Add Courses to options
    if (numOfCourses > 0) {
      options = new String[numOfCourses];
      Main.addCourseOptions(options, courses);
    } else {
      options = new String[1];
      options[0] = "No courses to filter by!";
    }

    Main.printOptions(titles, options, Main.MAIN_PROMPT);

    // Get Option
    String option = Main.sc.next();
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
        viewAssignmentsMenu(student, student.getAssignments(course), course, null, false);
        return;
      }
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    filterAssignmentsByCourseMenu(student);
  }

  // Menu 8: Student - View Courses
  public static void viewCoursesMenu(Student student) 
  {
    String[] titles = { "=== View Courses ===", "Here are all your courses:\n" };
    ArrayList < Course> courses = student.getCourses ();
    int numOfCourses = courses.size ();
    String[] options;

    //add courses to options: drop + view graded assignments
    if ( numOfCourses > 0) 
    {
        options = new String [ numOfCourses + 1];
        for ( int i = 0; i < numOfCourses; i++) 
        {
            Course c = courses.get ( i);
            options [ i] = ( i + 1) + ". " + c.getName () + " (" + c.getCourseID () + ")";
        }
        options[ numOfCourses] = ( numOfCourses + 1) + ". Drop a Course";
        options [ numOfCourses + 1] = ( numOfCourses + 2) + ". View Graded Assignments";
    } 
    else 
    {
        options = new String [] { "No courses enrolled!" };
    }

    Main.printOptions ( titles, options, Main.MAIN_PROMPT);

    //get option   
    String option = Main.sc.next ();
    boolean shouldContinue = Main.checkMenuOption ( option, true);
    if ( !shouldContinue) 
      return;

    //validate input
    boolean isValid = Main.validateInput ( option, "int", options.length);
    if ( !isValid) 
    {
        viewCoursesMenu ( student);
        return;
    }

    //drop course 
    if ( numOfCourses > 0 && option.equals ( String.valueOf ( numOfCourses + 1))) 
    {
        dropCourseMenu ( student);
        return;
    }
    //view graded assignment
    else if ( numOfCourses > 0 && option.equals ( String.valueOf(numOfCourses + 2))) 
    {
      viewGradedAssignmentsMenu ( student);
      return;
  }
    //view assignments for selected course
    else if ( numOfCourses > 0) 
    {
      int courseIndex = Integer.parseInt ( option) - 1;
      if ( courseIndex >= 0 && courseIndex < numOfCourses) 
      {
        Course course = courses.get ( courseIndex);
        viewAssignmentsMenu ( student, student.getAssignments ( course), course, null, false);
        return;
      }
    }

    System.out.println ( Main.DEFAULT_ERROR_PROMPT);
    viewCoursesMenu ( student);
  }

// Menu 9: Student - Drop Course
public static void dropCourseMenu ( Student student) 
{ 
  String [] titles = { "=== Drop a Course ===", "Select a course to drop:\n" };
  ArrayList < Course> courses = student.getCourses ();
  int numOfCourses = courses.size ();
  String [] options;

  //add courses to options
    if ( numOfCourses > 0) 
    {
      options = new String [ numOfCourses];
      Main.addCourseOptions ( options, courses); 
    } 
    else 
    {
      options = new String [ 1];
      options [ 0] = "No courses to drop!";
    }

    Main.printOptions(titles, options, Main.MAIN_PROMPT);

    //get option
    String option = Main.sc.next ();
    boolean shouldContinue = Main.checkMenuOption ( option, true);
    if ( !shouldContinue) 
      return;
    
    //validate input
    boolean isValid = Main.validateInput ( option, "int", options.length);
    if ( !isValid) 
    {
        dropCourseMenu ( student);
        return;
    }

    //drop selected course
    if ( numOfCourses > 0) 
    {
        int courseIndex = Integer.parseInt ( option) - 1;
        Course course = courses.get ( courseIndex);
        if ( course != null) 
        {
            student.dropCourse ( course);
            System.out.println ( "Dropped course: " + course.getName ());
        }
    }

    viewCoursesMenu ( student);
  }

// Menu 10: Student - View Graded Assignments
public static void viewGradedAssignmentsMenu ( Student student) 
{
  String [] titles = { "=== View Graded Assignments ===", "Here are your graded assignments:\n" };
  ArrayList < StudentAssignment> gradedAssignments = student.getGradedAssignments ();
  int numOfAssignments = gradedAssignments.size ();
  String [] options;

  //add assignments to option
  if ( numOfAssignments > 0) 
  {
    options = new String [ numOfAssignments];
      for ( int i = 0; i < numOfAssignments; i++) 
      {
        StudentAssignment assignment = gradedAssignments.get ( i);
        Assignment assignmentInfo = assignment.getAssignmentInfo ();
        Course course = assignmentInfo.getCourse ();

        options [ i] = ( i + 1) + ". " + course.getName () + ": " + assignmentInfo.getName ()
                       + " - Grade: " + assignment.getGrade () * assignmentInfo.getMaxScore () + " / "
                       + assignmentInfo.getMaxScore ();
      }
    } 
    else 
    {
      options = new String [ 1];
      options [ 0] = "No graded assignments!";
    }

    Main.printOptions ( titles, options, Main.MAIN_PROMPT);

    //get option
    String option = Main.sc.next ();
    boolean shouldContinue = Main.checkMenuOption ( option, true);
    if ( !shouldContinue) 
      return;

    //validate input
    boolean isValid = Main.validateInput ( option, numOfAssignments > 0 ? "int" : "string", options.length);
    if ( !isValid) 
    {
        viewGradedAssignmentsMenu ( student);
        return;
    }

    //assignment detail
    if ( numOfAssignments > 0) 
    {
      int assignmentIndex = Integer.parseInt ( option) - 1;
      if ( assignmentIndex >= 0 && assignmentIndex < numOfAssignments) 
      {
        StudentAssignment assignment = gradedAssignments.get ( assignmentIndex);
        Assignment assignmentInfo = assignment.getAssignmentInfo ();
        System.out.println ( "\n=== Assignment Detail ===");
        System.out.println ( "Course: " + assignmentInfo.getCourse ().getName ());
        System.out.println ( "Assignment: " + assignmentInfo.getName ());
        System.out.println ( "Grade: " + assignment.getGrade () + " / " + assignmentInfo.getMaxScore());
      }
    }

    studentMainMenu(student);
  }
}
