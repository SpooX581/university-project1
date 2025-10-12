package staff.president;

import java.util.List;

import main.Main;
// School
import school.Department;
import school.University;

// Staff
import staff.departmentHead.DepartmentHead;
import staff.StaffMenu;

public class PresidentMenu {
    public static final boolean ALLOW_MAIN = true;
    public static final boolean ALLOW_BACK = true;
    public static final boolean SHOW_PROMPT = true;

    // menu 1: main menu
    public static void presidentMainMenu(President president) {
        String[] titles = { "Hi " + president.getName() + "!",
                "You are managing " + president.getUniversity().getName() + ".",
                "What do you want to do?"
        };
        String[] options = {
                "1. View Departments",
                "2. Manage Deparments",
        };

        Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, false);

        // get option
        String option = Main.sc.next();
        if (!Main.checkMenuOption(option, ALLOW_MAIN))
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
            manageDepartmentsMenu(president);
            return;
        }

        System.out.println(Main.DEFAULT_ERROR_PROMPT);
        presidentMainMenu(president);
    }

    // menu 2: view department
    public static void viewDepartmentsMenu(President president) {
        String[] titles = { "=== View Departments ===",
                "Here are the departments:\n" };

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

        Main.printOptions(titles, null, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

        // get option
        String option = Main.sc.next();
        if (!Main.checkMenuOption(option, ALLOW_MAIN))
            return;

        // Check if the program should go back to previous menu
        if (Main.checkBackOption(option)) {
            presidentMainMenu(president);
            return;
        }

        if (!Main.validateInput(option, "string", 0)) {
            viewDepartmentsMenu(president);
            return;
        }
    }

    // menu 3: manage departments
    public static void manageDepartmentsMenu(President president) {
        List<Department> departments = president.getUniversity().getDepartments();

        String[] titles = { "=== Manage Departments ===",
                "Here are the departments:\n\n",
                "Which department do you want to manage?\n"
        };

        // list professors
        if (departments.size() > 0) {
            for (int i = 0; i < departments.size(); i++) {
                titles[1] += (i + 1) + ". " + departments.get(i).getName() + " (ID: "
                        + departments.get(i).getDepartmentID()
                        + ")\n";
            }
        } else {
            titles[1] += "No departments in this university!\n";
        }

        String[] options = { "1. Add a Department", "2. Remove a Department" };
        Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

        // get option
        String option = Main.sc.next();
        if (!Main.checkMenuOption(option, ALLOW_MAIN))
            return;

        // Check if the program should go back to previous menu
        if (Main.checkBackOption(option)) {
            presidentMainMenu(president);
            return;
        }

        // check input
        boolean isValid = Main.validateInput(option, "int", options.length);

        if (!isValid) {
            manageDepartmentsMenu(president);
            return;
        }

        if (option.equals("1")) {
            addDepartmentMenu(president);
            return;
        } else if (option.equals("2")) {
            removeDepartmentMenu(president);
            return;
        }

        System.out.println(Main.DEFAULT_ERROR_PROMPT);
        manageDepartmentsMenu(president);
    }

    // menu: add department
    public static void addDepartmentMenu(President president) {
        String[] titles = { "=== President - Add Department ===" };
        Main.printOptions(titles, null, "Enter Department's name", SHOW_PROMPT,
                ALLOW_MAIN, ALLOW_BACK);

        // get option
        String name = Main.sc.nextLine();
        if (!Main.checkMenuOption(name, ALLOW_MAIN))
            return;

        // Check if the program should go back to previous menu
        if (Main.checkBackOption(name)) {
            manageDepartmentsMenu(president);
            return;
        }

        if (!Main.validateInput(name, "string", 0)) {
            addDepartmentMenu(president);
            return;
        }

        // Create Department Head Name
        System.out.println("Enter Department Head's name (MAIN to main menu, BACK to previous menu, EXIT to exit): ");
        String deptHeadName = Main.sc.nextLine();
        if (!Main.checkMenuOption(deptHeadName, ALLOW_MAIN))
            return;

        // Check if the program should go back to previous menu
        if (Main.checkBackOption(deptHeadName)) {
            manageDepartmentsMenu(president);
            return;
        }

        if (!Main.validateInput(deptHeadName, "string", 0)) {
            addDepartmentMenu(president);
            return;
        }

        // Create Staff ID
        System.out.println(
                "Enter 9-digit Staff ID for the new department head (MAIN to main menu, BACK to previous menu, EXIT to exit):");
        String staffID = Main.sc.next();
        if (!Main.checkMenuOption(staffID, ALLOW_MAIN))
            return;

        // Check if the program should go back to previous menu
        if (Main.checkBackOption(staffID)) {
            manageDepartmentsMenu(president);
            return;
        }

        if (staffID.length() != 9) {
            System.out.println("ERROR: Staff ID must be 9 digits!");
            addDepartmentMenu(president);
            return;
        }

        // Create Department
        Department newDepartment = new Department(name, president.getUniversity());
        president.addDepartment(newDepartment);

        // Create Department Head
        new DepartmentHead(deptHeadName, newDepartment, staffID);
        System.out.println("Department " + name + " with Department Head " + deptHeadName + " added successfully!");
        manageDepartmentsMenu(president);
    }

    // menu: remove department
    public static void removeDepartmentMenu(President president) {
        University university = president.getUniversity();
        List<Department> departments = university.getDepartments();
        String[] titles = { "=== President - Remove Department ===",
                "WARNING: All the professors and courses in the department will also be removed!",
                "Which department do you want to remove:\n"
        };

        String[] options;
        if (departments.size() > 0) {
            options = new String[departments.size()];
            for (int i = 0; i < departments.size(); i++) {
                options[i] = (i + 1) + ". " + departments.get(i).getName();
            }
        } else {
            options = new String[] { "No departments to remove!" };
            Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

            // Go back to manage Departments Menu
            manageDepartmentsMenu(president);
            return;
        }

        Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

        // get option
        String option = Main.sc.next();
        if (!Main.checkMenuOption(option, ALLOW_MAIN))
            return;

        // Check if the program should go back to previous menu
        if (Main.checkBackOption(option)) {
            manageDepartmentsMenu(president);
            return;
        }

        boolean isValid = Main.validateInput(option, "int", options.length);
        if (!isValid) {
            removeDepartmentMenu(president);
            return;
        }

        int departmentsIndex = Integer.parseInt(option) - 1;
        Department department = departments.get(departmentsIndex);
        if (departments != null) {
            president.removeDepartment(department);
            System.out.println("Department " + department.getName() + " removed successfully!");
            manageDepartmentsMenu(president);
            return;
        }

        System.out.println(Main.DEFAULT_ERROR_PROMPT);
        removeDepartmentMenu(president);
    }
}
