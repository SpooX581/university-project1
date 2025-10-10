import java.util.List;

public class PresidentMenu {
    // menu 1: main menu
    public static void presidentMainMenu(President president) {
        String[] titles = { "Hi " + president.getName() + "!",
                "You are managing " + president.getUniversity().getName() + ".", // FIX
                "What do you want to do?"
        };
        String[] options = {
                "1. View Departments",
                "2. Manage Deparments",
                "3. Manage Professors",
                "4. Manage Courses"
        };

        Main.printOptions(titles, options, Main.MAIN_PROMPT);

        // get option
        String option = Main.sc.next();
        if (!Main.checkMenuOption(option, true))
            return;

        // check input
        boolean isValid = Main.validateInput(option, "int", options.length);
        if (!isValid) {
            presidentMainMenu(president);
            return;
        }

        if (option.equals("1")) {
            viewDepartmentsMenu(president);
            return;
        } else if (option.equals("2")) {
            // manageProfessorsMenu(president);
            return;
        } else if (option.equals("3")) {
            // manageCoursesMenu(president);
            return;
        } else if (option.equals("4")) {
            // manageCoursesMenu(president);
            return;
        }

        System.out.println(Main.DEFAULT_ERROR_PROMPT);
        presidentMainMenu(president);
    }

    // menu 2: view department
    public static void viewDepartmentsMenu(President president) {
        String[] titles = { "=== View Department ===",
                "Here are your departments:\n"};

        List<Department> departments = president.getUniversity().getDepartments();
        int numOfDepartments = departments.size();

        // Add Departments to titles
        if (numOfDepartments > 0) {
            for (int i = 0; i < numOfDepartments; i++) {
                Department d = departments.get(i);
                String title = d.getName() + "\n" +
                               "Department Head: " + d.getDepartmentHead().getName() + "\n" +
                               "Number of Professors: " + d.getProfessors().size() + "\n" +
                               "Number of Courses: " + d.getCourses().size() + "\n";

                titles[1] += Main.formatInfo(i, title, null);
            }
        } else {
            titles[1] = "No departments to view!";
        }

        Main.printOptions(titles, null, Main.MAIN_PROMPT);

        // get option
        String option = Main.sc.next();
        if (!Main.checkMenuOption(option, true))
            return;

        if (!Main.validateInput(option, "string", 0)) {
            viewDepartmentsMenu(president);
            return;
        }
    }
}
