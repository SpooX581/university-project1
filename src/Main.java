import java.util.Scanner;
import java.io.FileReader;
import java.time.LocalDate;
import com.google.gson.*;
import helpers.LocalDateAdapter;

public class Main {
    // Constants
    private static final String START_PROMPT = "Please enter your option (EXIT to exit program): ";
    private static final String MAIN_PROMPT = "Please enter your option (MAIN to go to main menu, EXIT to exit program): ";
    private static final String DEFAULT_ERROR_PROMPT = "ERROR: Please enter a valid option!";

    // Variables
    private static Scanner sc;
    private static University university;

    private static void printOptions(String[] titles, String[] options, String prompt) {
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

    private static boolean validateInput(String option, String type, int numOfOptions) {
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
    private static boolean checkMenuOption(String option, boolean allowMain) {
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
        String[] options = { "1. Staff", "2. Student", "3. Create a new account" };
        printOptions(titles, options, START_PROMPT);

        // Get Option
        String option = sc.nextLine();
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
            System.out.println("Staff Login");
        } else if (option.equals("2")) {
            studentLogin();
        } else if (option.equals("3")) {
            System.out.println("Create a new account");
        } else {
            mainMenu();
        }
    }

    // Menu 2: Student Log in
    public static void studentLogin() {
        // Print Texts
        String[] titles = { "===Student Log in===" };
        printOptions(titles, null, "Enter your 9-digit Student ID (or EXIT to exit program): ");

        // Get Option
        String studentId = sc.nextLine();

        // Check if the program should exit
        boolean shouldContinue = checkMenuOption(studentId, false);
        if (!shouldContinue)
            return;

        // Validate Input
        boolean isValid = validateInput(studentId, "string", 0);
        if (!isValid) {
            System.out.println("ERROR: Please enter a valid Student ID!");
            studentLogin();
            return;
        }

        // Check if Student ID is 9 digits
        if (studentId.length() != 9) {
            System.out.println("ERROR: Student ID must be 9 digits!");
            studentLogin();
            return;
        }

        // Check Student ID
        Student student = university.checkStudentID(studentId);
        if (student != null) {
            System.out.println("Login successful!");
            System.out.println("Student: " + studentId);
            studentMainMenu(student);
            return;
        }

        System.out.println("ERROR: Student ID not found, please try again!");
        studentLogin();
    }

    // Menu 3: Student Main Menu
    public static void studentMainMenu(Student student) {
        // Print Texts
        String[] titles = { "Hi " + student.getName() + "!", "What do you want to do?" };
        String[] options = { "1. View Assignments", "2. View Courses", "3. View Schedule" };
        printOptions(titles, options, MAIN_PROMPT);

        // Get Option
        String option = sc.nextLine();
        boolean shouldContinue = checkMenuOption(option, true);
        if (!shouldContinue)
            return;

        // Validate Input
        boolean isValid = validateInput(option, "int", options.length);
        if (!isValid) {
            System.out.println(DEFAULT_ERROR_PROMPT);
            studentMainMenu(student);
            return;
        }

        if (option.equals("1")) {
            // viewAssignments(student);
        } else if (option.equals("2")) {
            // viewCourses(student);
        } else if (option.equals("3")) {
            // viewSchedule(student);
        } else {
            System.out.println(DEFAULT_ERROR_PROMPT);
            studentMainMenu(student);
        }
    }

    // Menu 4: Student - View Assignments
    // public static void viewAssignments(Student student) {
    // for (Course course : student.getCourses()) {
    // System.out.println("Course: " + course.getCourseName());
    // for (Assignment assignment : course.getAssignments()) {
    // System.out.println(" - " + assignment.getAssignmentName() + ": " +
    // assignment.getDescription()
    // + " (Due: " + assignment.getDueDate() + ")");
    // }
    // }

    // String[] texts = { "===View Assignments===", "Here are all your assignments:
    // ", "What do you want to do?",
    // "1. Complete an Assignment", "2. Filter Assignments", MAIN_PROMPT };
    // printOptions(texts);

    // String option = sc.nextLine();

    // if (option.equals("1")) {
    // // completeAssignment(sc, student);
    // } else if (option.equals("2")) {
    // // filterAssignments(sc, student);
    // } else if (option.equalsIgnoreCase("MAIN")) {
    // System.out.println("Back to main menu");
    // mainMenu();
    // } else if (option.equalsIgnoreCase("EXIT")) {
    // System.out.println("Goodbye!");
    // } else {
    // System.out.println("System Error! Please choose again!");
    // viewAssignments(student);
    // }
    // }

    // Menu 5: Student - Complete Assignment

    // Main Method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Main.sc = scanner;

        // University
        University SJSU = new University("San Jose State University", "San Jose, CA", 5.0);
        Main.university = SJSU;

        // Department
        Department CSDept = new Department("Computer Science Department");
        SJSU.addDepartment(CSDept);

        // Professor
        Professor prof = new Professor("Telvin Zhong", CSDept);
        SJSU.addProfessor(prof);

        // Course
        Course CS151 = new Course("CS151", prof);
        SJSU.addCourse(CS151);

        // Assignments
        Assignment codingHW = new Assignment("Coding HW", LocalDate.now(), 10.0, CS151);
        Assignment midtermOne = new Assignment("Midterm 1", LocalDate.now(), 50.0, CS151);
        Assignment finalExam = prof.addAssignment(CS151, "Final Exam", LocalDate.now(), 150.0);
        prof.removeAssignment(CS151, midtermOne);
        prof.addAssignment(CS151);
        prof.removeAssignment(CS151, finalExam);

        // Getting Students Data
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
                .setPrettyPrinting()
                .create();
        try {
            FileReader reader = new FileReader("data/students.json");
            Student[] students = gson.fromJson(reader, Student[].class);

            for (Student student : students) {
                SJSU.addStudent(student);
                CS151.addStudent(student);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        mainMenu();
    }
}