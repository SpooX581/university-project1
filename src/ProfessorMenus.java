public class ProfessorMenus extends StaffMenu {
  public static void professorMainMenu(Professor professor) {
    // Print Texts
    String[] titles = { "Hi " + professor.getName() + "!", "What do you want to do?" };
    String[] options = { "1. View Assignments", "2. View Courses", "3. View Schedule" };
    Main.printOptions(titles, options, Main.MAIN_PROMPT);
  }
}
