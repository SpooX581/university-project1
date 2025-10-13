package main;

import java.util.Scanner;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.ArrayList;

// School
import school.Assignment;
import school.Course;
import school.Department;
import school.University;

// Staff
import staff.departmentHead.DepartmentHead;
import staff.professor.Professor;
import staff.StaffMenu;
import staff.president.President;

// Student
import student.Student;
import student.StudentMenus;

// Exceptions
import exceptions.TooManyInstancesException;

public class Main {
    // Constants
    public static final String MAIN_OPTION = "MAIN to go to main menu";
    public static final String EXIT_OPTION = "EXIT to exit program";
    public static final String BACK_OPTION = "BACK to go to previous menu";
    public static final String DEFAULT_ERROR_PROMPT = "\nERROR: Please enter a valid option!";
    public static final int MAX_INSTANCES = 100;

    // Variables
    public static Scanner sc;
    public static University university;
    public static ArrayList<String> menuInputs = new ArrayList<String>();

    // Add Students to Options
    public static void addStudentOptions(String[] options, ArrayList<Student> students) {
        for (int i = 0; i < students.size(); i++) {
            options[i] = ((i + 1) + ". " + students.get(i).getName());
        }
    }

    // Add Courses to Options
    public static void addCourseOptions(String[] options, ArrayList<Course> courses) {
        for (int i = 0; i < courses.size(); i++) {
            options[i] = ((i + 1) + ". " + courses.get(i).getName());
        }
    }

    // Add Assignments to Options
    public static void addAssignmentOptions(String[] options, ArrayList<Assignment> assignments) {
        for (int i = 0; i < assignments.size(); i++) {
            options[i] = ((i + 1) + ". " + assignments.get(i).getName());
        }
    }

    // Print Texts for UI
    public static void printOptions(String[] titles, String[] options, String prompt, boolean showPrompt,
            boolean allowMain, boolean allowBack) {
        System.out.println();
        if (titles != null) {
            for (String text : titles) {
                System.out.println(text);
            }
        }
        if (options != null) {
            for (String text : options) {
                System.out.println(text);
            }
        }
        String allowedOptions = "";
        if (allowMain)
            allowedOptions += MAIN_OPTION + ", ";
        if (allowBack)
            allowedOptions += BACK_OPTION + ", ";

        if (showPrompt) {
            System.out.println("\nUse :: to enter multiple options.");
            if (prompt != null) {
                System.out.println(prompt + " (" + allowedOptions + EXIT_OPTION + "): ");
            } else {
                System.out.println("Please enter your option (" + allowedOptions + EXIT_OPTION + "): ");
            }
        }
    }

    // Add format info
    public static String formatInfo(int index, String title, HashMap<String, String> info) {
        String str = "\n" + (index + 1) + ". " + title + "\n";
        if (info != null) {
            for (String key : info.keySet()) {
                str += "  -" + key + ": " + info.get(key) + "\n";
            }
        }

        return str;
    }

    // Validate Input
    public static boolean validateInput(String option, String type, int numOfOptions) {
        // Check type of input
        try {
            if (type.equalsIgnoreCase("int")) {
                int optionInt = Integer.parseInt(option);
                if (optionInt >= 1 && optionInt <= numOfOptions) {
                    return true;
                }
            } else if (type.equalsIgnoreCase("string")) {
                if (option.length() > 0) {
                    return true;
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("ERROR: Please enter a valid " + type + "!");
            menuInputs.clear();
            return false;
        }

        menuInputs.clear();
        return false;
    }

    // Return true if the program should continue to the current menu's options
    public static boolean checkMenuOption(String option, boolean allowMain) {
        // Check if the program should exit
        if (option.equalsIgnoreCase("EXIT")) {
            System.out.println("Goodbye!");
            sc.close();
            System.exit(0);
            return false;
        }

        // Check if the program should go to main menu
        if (allowMain && option.equalsIgnoreCase("MAIN")) {
            System.out.println("Back to main menu");
            mainMenu();
            return false;
        }

        return true;
    }

    public static boolean checkBackOption(String option) {
        if (option.equalsIgnoreCase("BACK")) {
            System.out.println("Back to previous menu");
            return true;
        }

        return false;
    }

    public static String getMenuInputs(String input) {
        String[] inputsString = input.split("::");

        for (String s : inputsString) {
            menuInputs.add(s);
        }

        if (!menuInputs.isEmpty()) {
            return menuInputs.remove(0);
        }

        return input;
    }

    public static String getMenuInput() {
        if (!menuInputs.isEmpty()) {
            return menuInputs.remove(0);
        }

        return getMenuInputs(sc.nextLine());
    }

    // Menu 1: main menu
    public static void mainMenu() {
        // Print Texts
        String[] titles = { "Welcome to " + university.getName() + "!", "Who is logging in?" };
        String[] options = { "1. Staff", "2. Current Student", "3. New Student" };
        printOptions(titles, options, null, true, false, false);
        String option = getMenuInputs(sc.nextLine());

        // Get Option
        boolean shouldContinue = checkMenuOption(option, false);
        if (!shouldContinue)
            return;

        // Validate Input
        boolean isValid = validateInput(option, "int", options.length);
        if (!isValid) {
            mainMenu();
            return;
        }

        if (option.equals("1")) {
            StaffMenu.staffOptionsMenu();
            return;
        } else if (option.equals("2")) {
            StudentMenus.studentLoginMenu();
            return;
        } else if (option.equals("3")) {
            StudentMenus.newStudentMenu(university);
            return;
        }

        mainMenu();
    }

    // Main Method
    public static void main(String[] args) {
        sc = new Scanner(System.in);

        // Pre-loading data.
        try {
            // University
            University SJSU = new University("San Jose State University", "San Jose, CA", 5.0);
            university = SJSU;

            // President
            President president = new President("Cynthia Teniente-Matson", "000000001", SJSU);

            // Department
            Department CSDept = new Department("Computer Science Department", SJSU);
            Department CMPEDept = new Department("Computer Engineering Department", SJSU);
            SJSU.addDepartment(CSDept);
            SJSU.addDepartment(CMPEDept);

            // Department Head
            DepartmentHead CSDeptHead = new DepartmentHead("Paula Pena", CSDept, "123123123");
            DepartmentHead CMPEDeptHead = new DepartmentHead("Queen Branch", CMPEDept, "321321321");

            // Professor
            Professor CSProf1 = new Professor("Telvin Zhong", CSDept, "151151151", false);
            Professor CSProf2 = new Professor("Vivienne Hinton", CSDept, "146146146", false);

            Professor CMPEProf1 = new Professor("Dion Reilly", CMPEDept, "165165165", false);
            Professor CMPEProf2 = new Professor("Annabella Gibson", CMPEDept, "120120120", false);

            // CS151
            Course CS151 = new Course("CS151", CSProf1, CSDept);
            CSProf1.addAssignment(CS151, "CS151 Exam", LocalDate.of(2025, 12, 12), 50.0);

            // CS146 (no professor)
            Course CS146 = new Course("CS146", CSDept);
            Assignment a1 = new Assignment("CS146 Exam", LocalDate.of(2025, 12, 13), 50.0, CS146);

            // CMPE165
            Course CMPE165 = new Course("CMPE165", CMPEProf1, CSDept);
            CMPEProf1.addAssignment(CMPE165, "CMPE165 Exam", LocalDate.of(2025, 12, 11), 50.0);

            // CMPE120
            Course CMPE120 = new Course("CMPE120", CMPEProf2, CSDept);
            CMPEProf2.addAssignment(CMPE120, "CMPE120 Exam", LocalDate.of(2025, 12, 10), 50.0);

            // Student (Kaelen)
            Student s1 = new Student("Kaelen Pe Benito", "015382211", SJSU);
            s1.enrollCourse(CS151);
            s1.enrollCourse(CS146);
            s1.enrollCourse(CMPE165);
            s1.enrollCourse(CMPE120);

            // Student
            Student s2 = new Student("Tristan Clark Castillo", "123456789", SJSU);
            s2.enrollCourse(CS151);
            s2.enrollCourse(CS146);
            s2.enrollCourse(CMPE165);
            s2.enrollCourse(CMPE120);

            // Student
            Student s3 = new Student("Jordan Truong", "987654321", SJSU);
            // s3.enrollCourse(CS151);
            s3.enrollCourse(CS146);
            s3.enrollCourse(CMPE165);
            s3.enrollCourse(CMPE120);

            // Student
            Student s4 = new Student("Thi Ngoc Duyen Lam", "456123789", SJSU);
            // s4.enrollCourse(CS151);
            s4.enrollCourse(CS146);
            s4.enrollCourse(CMPE165);
            s4.enrollCourse(CMPE120);
        } catch (TooManyInstancesException e) {
            System.out.println(e.getMessage());
            return;
        }

        // Main Menu
        mainMenu();
        sc.close();
    }
}
