import java.util.ArrayList;

public class DepartmentHeadMenu extends StaffMenu 
{

    //menu 1: main menu
    public static void departmentHeadMainMenu ( DepartmentHead departmentHead) 
    {
        String [] titles = { "Hi " + departmentHead.getName () + "!",
                            "You are managing the " + departmentHead.getDepartment ().getName () + " department.",
                            "What do you want to do?"
                            };
        String [] options = {
            "1. View Department Info",
            "2. Manage Professors",
            "3. Manage Courses"
        };

        Main.printOptions ( titles, options, Main.MAIN_PROMPT);

        //get option
        String option = Main.sc.next ();
        if ( !Main.checkMenuOption ( option, true)) 
        return;

        //check input
        boolean isValid = Main.validateInput ( option, "int", options.length);
        if ( !isValid) 
        {
            departmentHeadMainMenu ( departmentHead);
            return;
        }

       if ( option.equals ( "1")) 
       { 
            viewDepartmentInfo ( departmentHead); 
            return; 
        } 
        else if ( option.equals ( "2")) 
        { 
            manageProfessorsMenu ( departmentHead); 
            return; 
        } 
        else if ( option.equals ( "3")) 
        { 
            manageCoursesMenu ( departmentHead); 
            return;
        }

                System.out.println ( Main.DEFAULT_ERROR_PROMPT);
                departmentHeadMainMenu ( departmentHead);
    }


    //menu 2: view department
    public static void viewDepartmentInfo ( DepartmentHead departmentHead) 
    {
        Department department = departmentHead.getDepartment ();
        String [] titles = { "=== View Department ===",
                            "Here is your department:\n" + 
                            "Name: " + department.getName () + "\n" + 
                            "Number of Professors: " + department.getProfessors ().size () + "\n"+
                            "Number of Courses: " + department.getCourses ().size () + "\n"
                            };

        Main.printOptions ( titles, null, Main.MAIN_PROMPT);

        //get option
        String option = Main.sc.next ();
        if ( !Main.checkMenuOption ( option, true)) 
        return;

        if ( !Main.validateInput ( option, "string", 0)) 
        {
            viewDepartmentInfo ( departmentHead);
            return;
        } 
        /*else 
        {
            System.out.println ( Main.DEFAULT_ERROR_PROMPT);
            /viewDepartmentInfo ( departmentHead);
        }*/
    }

    //menu 3: manage professors
    public static void manageProfessorsMenu ( DepartmentHead departmentHead) 
    {
        Department department = departmentHead.getDepartment ();
        ArrayList <Professor> professors = department.getProfessors ();

        String [] titles = { "=== Manage Professors (" + department.getName() + ") ===",
                            "Here are the professors in this department:\n"
                             };

        //list professors
        if ( professors.size () > 0) 
        {
            for ( int i = 0; i < professors.size (); i++) 
            {
                titles [1] += (i + 1) + ". " + professors.get (i).getName () + " (ID: " + professors.get (i).getStaffID () + ")\n";
            }
        } 
        else
        {
            titles [1] += "No professors in this department!\n";
        }

        String [] options = { "1. Add a Professor", "2. Remove a Professor" };
        Main.printOptions ( titles, options, Main.MAIN_PROMPT);

        //get option
        String option = Main.sc.next ();
        if ( !Main.checkMenuOption(option, true)) 
        return;

        //check input
        boolean isValid = Main.validateInput ( option, "int", options.length);

        if ( !isValid) 
        {
            manageProfessorsMenu ( departmentHead);
            return;
        }

        if ( option.equals ( "1")) 
        {
            addProfessorMenu ( departmentHead);
        } 
        else if ( option.equals ( "2")) 
        {
            removeProfessorMenu ( departmentHead);
        } else 
        {
            System.out.println ( Main.DEFAULT_ERROR_PROMPT);
            manageProfessorsMenu ( departmentHead);
        }
    }

    //menu 4: manage courses
    public static void manageCoursesMenu ( DepartmentHead departmentHead) 
    {
        Department department = departmentHead.getDepartment ();
        ArrayList<Course> courses = department.getCourses ();

        String [] titles = { "=== Manage Courses (" + department.getName () + ") ===",
                            "Here are the courses in this department:\n"
                            };

        //list courses
        if ( courses.size () > 0) 
        {
            for ( int i = 0; i < courses.size (); i++) 
            {
                titles [1] += (i + 1) + ". " + courses.get (i).getName () + "\n";
            }
        } 
        else 
        {
            titles [1] += "No courses in this department!\n";
        }

        //get option
        String [] options = { "1. Add a Course", "2. Remove a Course" };
        Main.printOptions ( titles, options, Main.MAIN_PROMPT);

        String option = Main.sc.next ();
        if ( !Main.checkMenuOption ( option, true)) 
        return;

        //check input 
        boolean isValid = Main.validateInput ( option, "int", options.length);
        if ( !isValid) 
        {
            manageCoursesMenu ( departmentHead);
            return;
        }

        if ( option.equals ( "1")) 
        {
            addCourseMenu ( departmentHead);
        }
        else if ( option.equals ( "2")) 
        {
            removeCourseMenu ( departmentHead);
        } 
        else 
        {
            System.out.println ( Main.DEFAULT_ERROR_PROMPT);
            manageCoursesMenu ( departmentHead);
        }
    }

    //menu: add professor
    public static void addProfessorMenu ( DepartmentHead departmentHead) 
    {
        Department department = departmentHead.getDepartment ();
        String [] titles = { "=== Department Head - Add Professor (" + department.getName() + ") ==="};
        Main.printOptions ( titles, null, "Enter professor's name (EXIT to exit, MAIN to main menu): ");

        //get option
        String name = Main.sc.next ();
        if ( !Main.checkMenuOption ( name, true)) 
        return;

        if ( !Main.validateInput ( name, "string", 0)) 
        {
            addProfessorMenu ( departmentHead);
            return;
        }

        //get id and check
        System.out.println ( "Enter 9-digit Staff ID for the new professor:");
        String staffID = Main.sc.next ();
        if ( staffID.length () != 9) 
        {
            System.out.println ( "ERROR: Staff ID must be 9 digits!");
            addProfessorMenu ( departmentHead);
            return;
        }

        Professor newProfessor = new Professor ( name, department, staffID);
        Main.university.addProfessor ( newProfessor);
        department.addProfessor ( newProfessor);    //call method
        System.out.println ( "Professor " + name + " added successfully!");

        manageProfessorsMenu ( departmentHead);
    }

    //remove professor
    public static void removeProfessorMenu ( DepartmentHead departmentHead) 
    {
        Department department = departmentHead.getDepartment ();
        ArrayList<Professor> professors = department.getProfessors ();

        String [] titles = { "=== Department Head - Remove Professor (" + department.getName() + ") ===",
                            "Which professor do you want to remove:\n"
                            };

        String [] options;
        if ( professors.size() > 0) 
        {
            options = new String [ professors.size ()];
            for  ( int i = 0; i < professors.size (); i++) 
            {
                options [i] = (i + 1) + ". " + professors.get (i).getName ();
            }
        } 
        else 
        {
            options = new String [] { "No professors to remove!" };
        }

        Main.printOptions ( titles, options, Main.MAIN_PROMPT);

        //get option
        String option = Main.sc.next ();
        if ( !Main.checkMenuOption ( option, true)) 
        return;

        boolean isValid = Main.validateInput ( option, "int", options.length);
        if ( !isValid) 
        {
            removeProfessorMenu ( departmentHead);
            return;
        }

        if ( professors.size () > 0) 
        {
            int professorIndex = Integer.parseInt ( option) - 1;
            Professor professor = professors.get ( professorIndex);
            if ( professor != null) 
            { 
                department.removeProfessor ( professor);   
                System.out.println ( "Professor " + professor.getName () + " removed successfully!");
            }
        } 
        else 
        {
            System.out.println ( "No professors to remove!");
            return;
        }

        manageProfessorsMenu ( departmentHead);
    }

    // add course
    public static void addCourseMenu ( DepartmentHead departmentHead) 
    {
        Department department = departmentHead.getDepartment ();
        String [] titles = { "=== Department Head - Add Course (" + department.getName () + ") ===" };
        Main.printOptions ( titles, null, "Enter course name (EXIT to exit, MAIN to main menu): ");

        // get option
        String courseName = Main.sc.next ();
        if ( !Main.checkMenuOption ( courseName, true)) 
        return;

        if ( !Main.validateInput ( courseName, "string", 0)) 
        {
            addCourseMenu ( departmentHead);
            return;
        }

        Course newCourse = new Course ( courseName, null); 
        Main.university.addCourse ( newCourse);
        
        System.out.println ( "Course " + courseName + " added successfully!");

        manageCoursesMenu ( departmentHead);
    }

    // remove course
    public static void removeCourseMenu ( DepartmentHead departmentHead) 
    {
        Department department = departmentHead.getDepartment ();
        ArrayList <Course> courses = department.getCourses ();

        String [] titles = { "=== Department Head - Remove Course (" + department.getName () + ") ===",
                            "Which course do you want to remove:\n"
                            };

        String [] options;
        if ( courses.size () > 0) 
        {
            options = new String [ courses.size ()];
            for ( int i = 0; i < courses.size (); i++) 
            {
                options [i] = (i + 1) + ". " + courses.get (i).getName ();
            }
        } 
        else 
        {
            options = new String [] { "No courses to remove!" };
            return;
        }

        Main.printOptions ( titles, options, Main.MAIN_PROMPT);

        //get option
        String option = Main.sc.next ();
        if ( !Main.checkMenuOption (option, true)) 
        return;

        boolean isValid = Main.validateInput ( option, "int", options.length);
        if ( !isValid) 
        {
            removeCourseMenu ( departmentHead);
            return;
        }

        if ( courses.size () > 0) 
        {
            int courseIndex = Integer.parseInt ( option) - 1;
            Course course = courses.get ( courseIndex);
            if ( course != null)
            {
                Main.university.getCourses().remove(course);
                System.out.println ( "Course " + course.getName () + " removed successfully!");
            }
        } 
        else 
        {
            System.out.println ( "No courses to remove!");
            manageCoursesMenu ( departmentHead);
            return;
        }
    }
}
