package main;

import java.util.Scanner;
import java.io.FileReader;
import java.time.LocalDate;
import com.google.gson.*;
import helpers.LocalDateAdapter;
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

public class Main {
    // Constants
    public static final String START_PROMPT = "\nPlease enter your option (EXIT to exit program): ";
    public static final String MAIN_PROMPT = "\nPlease enter your option (MAIN to go to main menu, EXIT to exit program): ";
    public static final String DEFAULT_ERROR_PROMPT = "\nERROR: Please enter a valid option!";

    // Variables
    public static Scanner sc;
    public static University university;
    public static String[] menuInput;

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
    public static void printOptions(String[] titles, String[] options, String prompt) {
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
        if (prompt != null)
            System.out.println(prompt);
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
            return false;
        }

        return false;
    }

    // Return true if the program should continue to the current menu's options
    public static boolean checkMenuOption(String option, boolean allowMain) {
        // Check if the program should exit
        if (option.equalsIgnoreCase("EXIT")) {
            System.out.println("Goodbye!");
            sc.close();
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

    // Menu 1: main menu
    public static void mainMenu() {
        // Print Texts
        String[] titles = { "Welcome to " + university.getName() + "!", "Who is logging in?" };
        String[] options = { "1. Staff", "2. Student" };
        printOptions(titles, options, START_PROMPT);

        // Get Option
        String option = sc.next();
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
        }

        mainMenu();
    }

    // Main Method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        sc = scanner;

        // University
        University SJSU = new University("San Jose State University", "San Jose, CA", 5.0);
        university = SJSU;

        // President
        President president = new President("Brock Purdy", "090909090", SJSU);

        // Department
        Department CSDept = new Department("Computer Science Department", SJSU);
        SJSU.addDepartment(CSDept);

        // Department Head
        DepartmentHead deptHead = new DepartmentHead("Fred Warner", CSDept, "545454545");

        // Professor
        Professor prof = new Professor("Telvin Zhong", CSDept, "151515151", false);

        // CS151
        Course CS151 = new Course("CS151", prof, CSDept);
        Assignment codingHW = new Assignment("Coding HW", LocalDate.of(2025, 10, 11), 10.0, CS151);
        Assignment midtermOne = new Assignment("Midterm 1", LocalDate.of(2025, 10, 13), 50.0, CS151);

        // CMPE165
        Course CMPE165 = new Course("CMPE165", prof, CSDept);
        prof.addAssignment(CMPE165, "Midterm 1", LocalDate.of(2025, 10, 12), 50.0);
        prof.addAssignment(CMPE165, "Project Design", LocalDate.of(2025, 10, 14), 100.0);

        // CS146 (no professor)
        Course CS146 = new Course("CS146", CSDept);

        // Getting Students Data
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
                .setPrettyPrinting()
                .create();
        try {
            FileReader reader = new FileReader("data/students.json");
            Student[] students = gson.fromJson(reader, Student[].class);

            for (Student student : students) {
                student.setUniversity(SJSU);
                CS151.addStudent(student);

                if (student.getStudentID().equals("123456789")) {
                    CMPE165.addStudent(student);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        mainMenu();

        sc.close();
    }
}
