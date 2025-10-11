import java.util.ArrayList;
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
                "Here are your departments:\n" };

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

    // menu 3: manage professors
    public static void manageDepartmentsMenu(President president) {
        List<Department> departments = president.getUniversity().getDepartments();

        String[] titles = { "=== Manage Departments ===",
                "Here are the departments in this university:\n"
        };

        // list professors
        if (departments.size() > 0) {
            for (int i = 0; i < departments.size(); i++) {
                titles[1] += (i + 1) + ". " + departments.get(i).getName() + " (ID: " + departments.get(i).getDepartmentID()
                        + ")\n";
            }
        } else {
            titles[1] += "No departments in this university!\n";
        }

        String[] options = { "1. Add a Department", "2. Remove a Department" };
        Main.printOptions(titles, options, Main.MAIN_PROMPT);

        // get option
        String option = Main.sc.next();
        if (!Main.checkMenuOption(option, true))
            return;

        // check input
        boolean isValid = Main.validateInput(option, "int", options.length);

        if (!isValid) {
            manageDepartmentsMenu(president);
            return;
        }

        if (option.equals("1")) {
            addDepartmentsMenu(president);
        } else if (option.equals("2")) {
            removeDepartmentsMenu(president);
        } else {
            System.out.println(Main.DEFAULT_ERROR_PROMPT);
            manageDepartmentsMenu(president);
        }
    }

    // menu: add professor
    public static void addDepartmentsMenu(President president) {
        String[] titles = { "=== President - Add Departments ===" };
        Main.printOptions(titles, null, "Enter Department's name (EXIT to exit, MAIN to main menu): ");

        // get option
        String name = Main.sc.next();
        if (!Main.checkMenuOption(name, true))
            return;

        if (!Main.validateInput(name, "string", 0)) {
            addDepartmentsMenu(president);
            return;
        }

        Department newDepartment = new Department(name);
        // president.addDepartment(newDepartment); NEEDS TO BE IMPLEMENTED
        System.out.println("Professor " + name + " added successfully!");

        addDepartmentsMenu(president);
    }

    public static void removeDepartmentsMenu(President president) {
        List<Department> departments = president.getUniversity().getDepartments();
        String[] titles = { "=== President - Remove Departments ===",
                "Which departments do you want to remove:\n"
        };

        String[] options;
        if (departments.size() > 0) {
            options = new String[departments.size()];
            for (int i = 0; i < departments.size(); i++) {
                options[i] = (i + 1) + ". " + departments.get(i).getName();
            }
        } else {
            options = new String[] { "No professors to remove!" };
            Main.printOptions(titles, options, null);

            // Go back to manage Professors Menu
            manageDepartmentsMenu(president);
            return;
        }

        Main.printOptions(titles, options, Main.MAIN_PROMPT);

        // get option
        String option = Main.sc.next();
        if (!Main.checkMenuOption(option, true))
            return;

        boolean isValid = Main.validateInput(option, "int", options.length);
        if (!isValid) {
            removeDepartmentsMenu(president);
            return;
        }

        if (departments.size() > 0) {
            int departmentsIndex = Integer.parseInt(option) - 1;
            Department department = departments.get(departmentsIndex);
            if (departments != null) {
                // departments.removeDepartment(departments); NEEDS TO BE IMPLEMENTED
                System.out.println("Professor " + department.getName() + " removed successfully!");
            }
        } else {
            System.out.println("No professors to remove!");
            return;
        }

        manageDepartmentsMenu(president);
    }
}
