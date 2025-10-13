package staff.departmentHead;

import java.util.ArrayList;
import java.util.HashMap;

import main.Main;
// School   
import school.Course;
import school.Department;
import school.University;
// Staff
import staff.StaffMenu;
import staff.professor.Professor;

// Exceptions
import exceptions.TooManyInstancesException;
import exceptions.UnauthorizedDepartmentAccessException;

public class DepartmentHeadMenu extends StaffMenu {
    public static final boolean ALLOW_MAIN = true;
    public static final boolean ALLOW_BACK = true;
    public static final boolean SHOW_PROMPT = true;

    // menu 1: main menu
    public static void departmentHeadMainMenu(DepartmentHead departmentHead) {
        String[] titles = { "Hi " + departmentHead.getName() + "!",
                "You are managing the " + departmentHead.getDepartment().getName() + " department.",
                "What do you want to do?"
        };
        String[] options = {
                "1. View Department Info",
                "2. Manage Professors",
                "3. Manage Courses"
        };

        Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, false);

        // get option
        String option = Main.getMenuInput();
        if (!Main.checkMenuOption(option, ALLOW_MAIN))
            return;

        // check input
        boolean isValid = Main.validateInput(option, "int", options.length);
        if (!isValid) {
            departmentHeadMainMenu(departmentHead);
            return;
        }

        if (option.equals("1")) {
            viewDepartmentInfo(departmentHead);
            return;
        } else if (option.equals("2")) {
            manageProfessorsMenu(departmentHead);
            return;
        } else if (option.equals("3")) {
            manageCoursesMenu(departmentHead);
            return;
        }

        System.out.println(Main.DEFAULT_ERROR_PROMPT);
        departmentHeadMainMenu(departmentHead);
    }

    // menu 2: view department
    public static void viewDepartmentInfo(DepartmentHead departmentHead) {
        Department department = departmentHead.getDepartment();
        String[] titles = { "=== View Department ===",
                "Here is your department:\n" +
                        "Name: " + department.getName() + "\n" +
                        "Number of Professors: " + department.getProfessors().size() + "\n" +
                        "Number of Courses: " + department.getCourses().size() + "\n"
        };

        Main.printOptions(titles, null, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

        // get option
        String option = Main.getMenuInput();
        if (!Main.checkMenuOption(option, ALLOW_MAIN))
            return;

        // Check if the program should go back to previous menu
        if (Main.checkBackOption(option)) {
            departmentHeadMainMenu(departmentHead);
            return;
        }

        if (!Main.validateInput(option, "string", 0)) {
            viewDepartmentInfo(departmentHead);
            return;
        }
    }

    // menu 3: manage professors
    public static void manageProfessorsMenu(DepartmentHead departmentHead) {
        Department department = departmentHead.getDepartment();
        ArrayList<Professor> professors = department.getProfessors();

        String[] titles = { "=== Manage Professors (" + department.getName() + ") ===",
                "Here are the professors in this department:\n", "What do you want to do?"
        };

        // list professors
        if (professors.size() > 0) {
            for (int i = 0; i < professors.size(); i++) {
                titles[1] += (i + 1) + ". " + StaffMenu.formatProfessorInfo(professors.get(i)) + "\n";
            }
        } else {
            titles[1] += "No professors in this department!\n";
        }

        String[] options = { "1. Add a Professor", "2. Remove a Professor", "3. Assign a Professor to a Course" };
        Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

        // get option
        String option = Main.getMenuInput();
        if (!Main.checkMenuOption(option, ALLOW_MAIN))
            return;

        // Check if the program should go back to previous menu
        if (Main.checkBackOption(option)) {
            departmentHeadMainMenu(departmentHead);
            return;
        }

        // check input
        boolean isValid = Main.validateInput(option, "int", options.length);

        if (!isValid) {
            manageProfessorsMenu(departmentHead);
            return;
        }

        if (option.equals("1")) {
            addProfessorMenu(departmentHead);
            return;
        } else if (option.equals("2")) {
            removeProfessorMenu(departmentHead);
            return;
        } else if (option.equals("3")) {
            selectCourseToAssignMenu(departmentHead);
            return;
        }

        System.out.println(Main.DEFAULT_ERROR_PROMPT);
        manageProfessorsMenu(departmentHead);
    }

    // menu 4: manage courses
    public static void manageCoursesMenu(DepartmentHead departmentHead) {
        Department department = departmentHead.getDepartment();
        ArrayList<Course> courses = department.getCourses();
        int numOfCourses = courses.size();
        String[] titles = { "=== Manage Courses (" + department.getName() + ") ===",
                "Here are the courses in this department:\n", "What do you want to do?"
        };

        // list courses
        if (numOfCourses > 0) {
            for (int i = 0; i < numOfCourses; i++) {
                Course course = courses.get(i);
                String title = course.getName();
                HashMap<String, String> info = new HashMap<String, String>();

                // Add assignment info
                info.put("Professor", course.getProfessor().getName());
                info.put("Number of Students", String.valueOf(course.getStudents().size()));
                info.put("Number of Assignments", String.valueOf(course.getAssignments().size()));

                titles[1] += Main.formatInfo(i, title, info);
            }
        } else {
            titles[1] += "No courses in this department!\n";
        }

        // get option
        String[] options = { "1. Add a Course", "2. Remove a Course" };
        Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

        String option = Main.getMenuInput();
        if (!Main.checkMenuOption(option, ALLOW_MAIN))
            return;

        // Check if the program should go back to previous menu
        if (Main.checkBackOption(option)) {
            departmentHeadMainMenu(departmentHead);
            return;
        }

        // check input
        boolean isValid = Main.validateInput(option, "int", options.length);
        if (!isValid) {
            manageCoursesMenu(departmentHead);
            return;
        }

        if (option.equals("1")) {
            addCourseMenu(departmentHead);
            return;
        } else if (option.equals("2")) {
            removeCourseMenu(departmentHead);
            return;
        }

        System.out.println(Main.DEFAULT_ERROR_PROMPT);
        manageCoursesMenu(departmentHead);
    }

    // menu: add professor
    public static void addProfessorMenu(DepartmentHead departmentHead) {
        Department department = departmentHead.getDepartment();
        University university = department.getUniversity();

        String[] titles = { "=== Department Head - Add Professor (" + department.getName() + ") ===" };
        Main.printOptions(titles, null, "Enter professor's name", SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

        // get option
        String name = Main.getMenuInput();
        if (!Main.checkMenuOption(name, ALLOW_MAIN))
            return;

        // Check if the program should go back to previous menu
        if (Main.checkBackOption(name)) {
            manageProfessorsMenu(departmentHead);
            return;
        }

        if (!Main.validateInput(name, "string", 0)) {
            addProfessorMenu(departmentHead);
            return;
        }

        // New Professor
        Professor newProfessor = new Professor(name, department, false);

        // checks if professor already exists
        if (university.getProfessors().contains(newProfessor)) {
            System.out.println("A professor with this Staff ID already exists. Try again.");
            addProfessorMenu(departmentHead);
            return;
        }

        try {
            departmentHead.addProfessor(newProfessor);
            System.out.println("Professor " + name + " added successfully!");
            manageProfessorsMenu(departmentHead);
            return;
        } catch (UnauthorizedDepartmentAccessException e) {
            System.out.println(e.getMessage());
            manageProfessorsMenu(departmentHead);
            return;
        }
    }

    // remove professor
    public static void removeProfessorMenu(DepartmentHead departmentHead) {
        Department department = departmentHead.getDepartment();
        ArrayList<Professor> professors = department.getProfessors();
        String[] titles = { "=== Department Head - Remove Professor (" + department.getName() + ") ===",
                "WARNING: This will remove the professor from all courses that they are teaching and from the University.\n",
                "Which professor do you want to remove:\n"
        };

        String[] options;
        if (professors.size() > 0) {
            options = new String[professors.size()];
            for (int i = 0; i < professors.size(); i++) {
                options[i] = (i + 1) + ". " + professors.get(i).getName();
            }
        } else {
            options = new String[] { "No professors to remove!" };
            Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

            // Go back to manage Professors Menu
            manageProfessorsMenu(departmentHead);
            return;
        }

        Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

        // get option
        String option = Main.getMenuInput();
        if (!Main.checkMenuOption(option, ALLOW_MAIN))
            return;

        // Check if the program should go back to previous menu
        if (Main.checkBackOption(option)) {
            manageProfessorsMenu(departmentHead);
            return;
        }

        boolean isValid = Main.validateInput(option, "int", options.length);
        if (!isValid) {
            removeProfessorMenu(departmentHead);
            return;
        }

        // Get professor and remove from department and university
        int professorIndex = Integer.parseInt(option) - 1;
        Professor professor = professors.get(professorIndex);
        if (professor != null) {
            try {
                departmentHead.removeProfessor(professor);
                System.out.println("Professor " + professor.getName() + " removed successfully!");
                manageProfessorsMenu(departmentHead);
                return;
            } catch (UnauthorizedDepartmentAccessException e) {
                System.out.println(e.getMessage());
                manageProfessorsMenu(departmentHead);
                return;
            }
        }

        System.out.println(Main.DEFAULT_ERROR_PROMPT);
        removeProfessorMenu(departmentHead);
    }

    // add course
    public static void addCourseMenu(DepartmentHead departmentHead) {
        Department department = departmentHead.getDepartment();
        String[] titles = { "=== Department Head - Add Course (" + department.getName() + ") ===" };
        Main.printOptions(titles, null, "Enter course name", SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

        // get option
        String courseName = Main.getMenuInput();
        if (!Main.checkMenuOption(courseName, ALLOW_MAIN))
            return;

        // Check if the program should go back to previous menu
        if (Main.checkBackOption(courseName)) {
            manageCoursesMenu(departmentHead);
            return;
        }

        if (!Main.validateInput(courseName, "string", 0)) {
            addCourseMenu(departmentHead);
            return;
        }

        // Create new course with no professor
        try {
            Course newCourse = new Course(courseName, department);
            departmentHead.addCourse(newCourse);
            System.out.println("Course " + courseName + " added successfully!");
            manageCoursesMenu(departmentHead);
            return;
        } catch (TooManyInstancesException e) {
            System.out.println("ERROR: " + e.getMessage());
            manageCoursesMenu(departmentHead);
            return;
        } catch (UnauthorizedDepartmentAccessException e) {
            System.out.println(e.getMessage());
            manageCoursesMenu(departmentHead);
            return;
        }
    }

    // remove course
    public static void removeCourseMenu(DepartmentHead departmentHead) {
        Department department = departmentHead.getDepartment();
        ArrayList<Course> courses = department.getCourses();

        String[] titles = { "=== Department Head - Remove Course (" + department.getName() + ") ===",
                "WARNING: This will remove the course from all professors, students, and from the University.\n\n",
                "Which course do you want to remove:\n"
        };

        String[] options;
        if (courses.size() > 0) {
            options = new String[courses.size()];
            for (int i = 0; i < courses.size(); i++) {
                options[i] = (i + 1) + ". " + courses.get(i).getName();
            }
        } else {
            options = new String[] { "No courses to remove!" };
            Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

            // Go back to manage Courses Menu
            manageCoursesMenu(departmentHead);
            return;
        }

        Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

        // get option
        String option = Main.getMenuInput();
        if (!Main.checkMenuOption(option, ALLOW_MAIN))
            return;

        // Check if the program should go back to previous menu
        if (Main.checkBackOption(option)) {
            manageCoursesMenu(departmentHead);
            return;
        }

        boolean isValid = Main.validateInput(option, "int", options.length);
        if (!isValid) {
            removeCourseMenu(departmentHead);
            return;
        }

        int courseIndex = Integer.parseInt(option) - 1;
        Course course = courses.get(courseIndex);
        if (course != null) {
            try {
                departmentHead.removeCourse(course);
                System.out.println("Course " + course.getName() + " removed successfully!");
                manageCoursesMenu(departmentHead);
                return;
            } catch (UnauthorizedDepartmentAccessException e) {
                System.out.println(e.getMessage());
                manageCoursesMenu(departmentHead);
                return;
            }
        }

        System.out.println(Main.DEFAULT_ERROR_PROMPT);
        removeCourseMenu(departmentHead);
    }

    // select course to assign professor to
    public static void selectCourseToAssignMenu(DepartmentHead departmentHead) {
        Department department = departmentHead.getDepartment();
        ArrayList<Course> courses = department.getCoursesWithoutProfessor();
        String[] titles = { "=== Department Head - Assign Professor to Course (" + department.getName() + ") ===",
                "Can only assign professors to courses that have no professor or have a substitute professor.\n",
                "Which course do you want to assign a professor to?\n"
        };

        /*
         * Add all courses that have no professor
         * or have a substitute professor to options
         */
        // options
        String[] options;
        if (courses.size() > 0) {
            options = new String[courses.size()];
            for (int i = 0; i < courses.size(); i++) {
                options[i] = (i + 1) + ". " + courses.get(i).getName();
            }
        } else {
            options = new String[] { "No courses to assign a professor to!" };
            Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

            // Go back to manage Courses Menu
            manageProfessorsMenu(departmentHead);
            return;
        }

        Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

        // Get option
        String option = Main.getMenuInput();
        if (!Main.checkMenuOption(option, ALLOW_MAIN))
            return;

        // Check if the program should go back to previous menu
        if (Main.checkBackOption(option)) {
            manageProfessorsMenu(departmentHead);
            return;
        }

        boolean isValid = Main.validateInput(option, "int", options.length);
        if (!isValid) {
            selectCourseToAssignMenu(departmentHead);
            return;
        }

        // Get course and send to next menu
        int courseIndex = Integer.parseInt(option) - 1;
        Course course = courses.get(courseIndex);
        if (course != null) {
            assignProfessorToCourseMenu(departmentHead, course);
            return;
        }

        System.out.println(Main.DEFAULT_ERROR_PROMPT);
        selectCourseToAssignMenu(departmentHead);
    }

    public static void assignProfessorToCourseMenu(DepartmentHead departmentHead, Course course) {
        Department department = departmentHead.getDepartment();
        ArrayList<Professor> professors = department.getProfessors();
        String[] titles = { "=== Department Head - Assign Professor to Course (" + department.getName() + ") ===",
                "Course: " + course.getName() + "\n",
                "Which professor do you want to assign to the course?\n"
        };

        // Add all professors in the department to options
        String[] options;
        if (professors.size() > 0) {
            options = new String[professors.size()];
            for (int i = 0; i < professors.size(); i++) {
                options[i] = (i + 1) + ". " + professors.get(i).getName();
            }
        } else {
            options = new String[] { "No professors to assign to this course!" };
            Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

            // Go back to select course to assign professor to menu
            manageProfessorsMenu(departmentHead);
            return;
        }

        Main.printOptions(titles, options, null, SHOW_PROMPT, ALLOW_MAIN, ALLOW_BACK);

        // Get option
        String option = Main.getMenuInput();
        if (!Main.checkMenuOption(option, ALLOW_MAIN))
            return;

        // Check if the program should go back to previous menu
        if (Main.checkBackOption(option)) {
            selectCourseToAssignMenu(departmentHead);
            return;
        }

        boolean isValid = Main.validateInput(option, "int", options.length);
        if (!isValid) {
            assignProfessorToCourseMenu(departmentHead, course);
            return;
        }

        // Get professor and assign to course
        int professorIndex = Integer.parseInt(option) - 1;
        Professor professor = professors.get(professorIndex);
        if (professor != null) {
            course.setProfessor(professor);
            System.out.println(
                    "Professor " + professor.getName() + " assigned to course " + course.getName() + " successfully!");
            manageProfessorsMenu(departmentHead);
            return;
        }

        System.out.println(Main.DEFAULT_ERROR_PROMPT);
        assignProfessorToCourseMenu(departmentHead, course);
        return;
    }
}
