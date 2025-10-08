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
}
