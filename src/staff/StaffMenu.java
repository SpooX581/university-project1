package staff;

// Staff
import staff.president.President;
import staff.president.PresidentMenu;
import staff.professor.Professor;
import staff.professor.ProfessorMenus;
import main.Main;
import staff.departmentHead.DepartmentHead;
import staff.departmentHead.DepartmentHeadMenu;

public class StaffMenu {
  // Helper Methods
  public static String formatProfessorInfo(Professor professor) {
    return professor.getName() + (professor.isSubstitute() ? " (ID Hidden)" : " (ID: " + professor.getStaffID() + ")");
  }

  // Menu 1: Staff Options
  public static void staffOptionsMenu() {
    String[] titles = { "=== Staff Options ===" };
    String[] options = { "1. Professor", "2. Department Head", "3. President" };
    Main.printOptions(titles, options, "What is your role? (MAIN to go to main menu, EXIT to exit program): ");

    // Get Option
    String option = Main.sc.next();
    boolean shouldContinue = Main.checkMenuOption(option, true);
    if (!shouldContinue)
      return;

    // Validate Input
    boolean isValid = Main.validateInput(option, "int", options.length);
    if (!isValid) {
      System.out.println(Main.DEFAULT_ERROR_PROMPT);
      staffOptionsMenu();
      return;
    }

    // Send to Login Menu based on role
    int role = Integer.parseInt(option);
    if (role >= 1 && role <= 3) {
      staffLoginMenu(role);
      return;
    }

    System.out.println(Main.DEFAULT_ERROR_PROMPT);
    staffOptionsMenu();
  }

  // Menu 2: Staff Log in
  public static void staffLoginMenu(int role) {
    String roleTitle = role == 1 ? "Professor" : role == 2 ? "Department Head" : "President";
    String[] titles = { "=== Staff Login (" + roleTitle + ") ===" };
    Main.printOptions(titles, null, "Enter your 9-digit Staff ID (MAIN to go to main menu, EXIT to exit program): ");

    // Get Option
    String staffID = Main.sc.next();

    // Check if the program should exit
    boolean shouldContinue = Main.checkMenuOption(staffID, true);
    if (!shouldContinue)
      return;

    // Validate Input
    boolean isValid = Main.validateInput(staffID, "string", 0);
    if (!isValid) {
      staffLoginMenu(role);
      return;
    }

    // Check if Student ID is 9 digits
    if (staffID.length() != 9) {
      System.out.println("ERROR: Staff ID must be 9 digits!");
      staffLoginMenu(role);
      return;
    }

    // CHECK ID
    Staff staff = Main.university.checkStaffID(staffID, role);
    if (staff != null) {
      System.out.println("Login successful!");
      System.out.println(roleTitle + " - Name: " + staff.getName() + " - Staff ID: " + staffID);

      if (role == 1) {
        ProfessorMenus.professorMainMenu((Professor) staff);
      } else if (role == 2) {
        DepartmentHeadMenu.departmentHeadMainMenu((DepartmentHead) staff);
      } else if (role == 3) {
        PresidentMenu.presidentMainMenu((President) staff);
      }

      return;
    }

    System.out.println("ERROR: Staff ID not found, please try again!");
    staffLoginMenu(role);
  }

}
