import java.util.Scanner;

public class Main 
{
    public static void main ( String[] args) 
    {
        Student student = new Student ( "Kaelen", 1230);

        Professor professor = new Professor ( "Telvin Zhong");
        Course course = new Course ( "CS 151", professor);

        Assignment a1 = new Assignment ( "Homework 1", new java.util.Date(), 100);
        Assignment a2 = new Assignment ( "Project 1", new java.util.Date(), 50);

        course.getAssignments().add(a1);
        course.getAssignments().add(a2);

        student.getCourses().add(course);

        mainMenu(student);
    }

    //////////////////Menu 1 //////////////////
    public static void mainMenu(Student student)
    {
        Scanner sc = new Scanner ( System.in);

        System.out.println ("Welcome to San Jose State University!");
        System.out.println ("Who is logging in?");
        System.out.println ("1. Staff");
        System.out.println ("2. Student");    
        System.out.println ("3. Create a new account");
        System.out.println ("Please enter your option (EXIT to exit program): ");

        String option = sc.nextLine();

        if (option.equals("1"))
        {
            staffMenu ();
            mainMenu ( student);
        }
        else if (option.equals("2"))
        {
            studentLogin ( student);
            mainMenu ( student);
        }
        else if (option.equals("3"))
        {
            System.out.println ( "System Error! Please choose again!");
            mainMenu ( student);
        }
        else if (option.equalsIgnoreCase("EXIT"))
        {
            System.out.println ( "Goodbye!");
            return;
        }
        else
        {
            System.out.println ( "System Error! Please choose again!");
            mainMenu ( student);
        }
    }

    ////////////////// Menu 2:Student Menu //////////////////
    public static void studentLogin(Student student)
    {
        Scanner sc = new Scanner ( System.in);
        System.out.println ( "===Student Log in===");
        System.out.println ( "Enter your Student ID (or EXIT to exit program): ");

        String studentId = sc.nextLine();

        if ( studentId.equalsIgnoreCase ( "EXIT"))
        {
            System.out.println ( "Goodbye!");
            return;
        }
        else                            
        {
            System.out.println ( "Login successful!");
            System.out.println ( "Student [" + studentId + "]");
            studentMainMenu ( student);
        }
    }

    ////////////////// Menu 3: Student Main Menu //////////////////
    public static void studentMainMenu(Student student)
    {
        Scanner sc = new Scanner (System.in);
        System.out.println ( "1. View Assignments");
        System.out.println ( "2. View Courses");
        System.out.println ( "3. View Schedule");
        System.out.println ( "EXIT: To exit the program ");
        System.out.println ( "MAIN: Back to main menu");
        System.out.println ( "Please enter your option: ");

        String option = sc.nextLine();

        if ( option.equals ( "1"))
        {
            viewAssignments ( student);
            studentMainMenu ( student);
        }
        else if ( option.equals("2"))
        {
            viewCourses ( student);
            studentMainMenu ( student);
        }
        else if ( option.equals ( "3"))
        {
            viewSchedule ( student);
            studentMainMenu ( student);
        }
        else if ( option.equalsIgnoreCase ( "EXIT"))
        {
            System.out.println ( "Goodbye!");
            return;
        }
        else if ( option.equalsIgnoreCase ( "MAIN"))
        {
            System.out.println ( "Back to main menu");
            mainMenu ( student);
        }
        else
        {
            System.out.println ( "System Error! Please choose again!");
            studentMainMenu ( student);
        }
    }

    ///////////////// Menu 4: Student - View Courses //////////////////
    public static void viewAssignments ( Student student)
    {
        Scanner sc = new Scanner ( System.in);

        System.out.println ( "===View Assignments===");
        System.out.println ( "Here are all your assignments: ");

        for ( Course course : student.getCourses())
        {
            System.out.println ( "Course: " + course.getCourseName());
            for ( Assignment assignment : course.getAssignments())
            {
                System.out.println ( " - " + assignment.getTitle());
                System.out.println ( " Due: " + assignment.getDueDate());
            }
        }

        System.out.println ( "What do you want to do?");
        System.out.println ( "1. Complete an Assignment");
        System.out.println ( "2. Filter Assignments");
        System.out.println ( "EXIT: To exit the program");
        System.out.println ( "MAIN: To go to the main menu");

        String option = sc.nextLine ();

        if ( option.equals ( "1")) 
        {
            completeAssignment ( student);
        } 
        else if ( option.equals ( "2")) 
        {
            filterAssignments ( student);
        } 
        else if ( option.equalsIgnoreCase ("MAIN")) 
        {
            System.out.println ( "Back to main menu");
            mainMenu ( student);
        } 
        else if ( option.equalsIgnoreCase ("EXIT")) 
        {
            System.out.println ( "Goodbye!");
        } 
        else 
        {
            System.out.println ( "System Error! Please choose again!");
            viewAssignments ( student);
        }
    }

    ///////////////// Menu 5: Student - View Courses //////////////////
    public static void completeAssignment ( Student student)
    {
        Scanner sc = new Scanner ( System.in);
        System.out.println ( "Which assignment do you want to complete?");

        int index = 1;
        for ( Course course : student.getCourses ()) 
        {
            for ( Assignment assignment : course.getAssignments ()) 
            {
                System.out.println ( index + ". " + assignment.getTitle ());
                System.out.println ( "Due: " + assignment.getDueDate ());
                index++;
            }
        }

        if ( index == 1) 
        { 
            System.out.println ( "You have no assignments.");
            return;
        }

        System.out.println ( "Choose the assignment to complete");
        System.out.println ( "EXIT: To exit the program");
        System.out.println ( "MAIN: To go to the main menu");

        String input = sc.nextLine();
        if ( input.equalsIgnoreCase ( "EXIT")) 
        {
            System.out.println ( "Goodbye!");
            return;
        } 
        else if ( input.equalsIgnoreCase ( "MAIN")) 
        {
            System.out.println ( "Back to main menu");
            mainMenu ( student);
        } 
        else if ( input.equals ( "1")) 
        {
            System.out.println ( "Congratulations! You completed assignment 1");
        } 
        else if ( input.equals ( "2")) 
        {
            System.out.println ( "Congratulations! You completed assignment 2");
        } 
        else if ( input.equals("3")) 
        {
            System.out.println ( "Congratulations! You completed assignment 3");
        } 
        else 
        {
            System.out.println ( "System Error! Please choose again!");
            completeAssignment ( student);
        }
    }

    ////////////////// Menu 6: Student - Complete Assignment (Part 2) //////////////////
    public static void completeAssignmentPart2 ( String assignmentName, String courseName)
    {
        Scanner sc = new Scanner ( System.in);

        System.out.println ( "Congratulations on completing " + assignmentName + " for " + courseName);

        System.out.println ( "What do you want to do?");
        System.out.println ( "1. View All Assignments");
        System.out.println ( "MAIN: To go to the main menu");
        System.out.println ( "EXIT: To exit the program");

        String option = sc.nextLine();
        if (option.equals ( "1")) 
        {
            System.out.println ( "Your assignment: " + assignmentName + " for " + courseName);
        } 
        else if ( option.equalsIgnoreCase ( "MAIN")) 
        {
            System.out.println ( "Back to main menu");
            mainMenu ( student);
        } 
        else if ( option.equalsIgnoreCase ( "EXIT")) {
            System.out.println ( "Goodbye!");
            return;
        } 
        else 
        {
            System.out.println ( "System Error! Please choose again!");
            completeAssignmentPart2 ( assignmentName, courseName);
        }  
    }

    ////////////////// Menu 7: Student - View Schedule //////////////////
    public static void filterAssignments ( Student student) 
    {
        Scanner sc = new Scanner ( System.in);

        System.out.println ( "=== Filter Assignments ===");
        System.out.println ( "How do you want to filter your assignments?");
        System.out.println ( "1. By Course");
        System.out.println ( "2. By Due Date");
        System.out.println ( "MAIN: To go to the main menu");
        System.out.println ( "EXIT: To exit the program");

        String option = sc.nextLine();

        if ( option.equals( "1")) 
        {
            System.out.println ( "Enter course name: ");
            String courseName = sc.nextLine ();
            for ( Course course : student.getCourses()) 
            {
                if ( course.getCourseName ().equalsIgnoreCase ( courseName)) 
                {
                    System.out.println ( "Assignments for course: " + courseName);
                    for ( Assignment assignment : course.getAssignments ()) 
                    {
                        System.out.println ( "- " + assignment.getTitle ());
                        System.out.println ( "Due: " + assignment.getDueDate());
                    }
                }
            }
            filterAssignmentsMenu8 ( student);
        }
        else if ( option.equals ( "2")) 
        {
            System.out.println ( "Assignments sorted by due date: ");
            for ( Course course : student.getCourses ()) 
            {
                for ( Assignment assignment : course.getAssignments ()) 
                {
                    System.out.println ( "- " + assignment.getTitle ());
                    System.out.println ( "Due: " + assignment.getDueDate ());
                }
            }
            filterAssignmentsMenu8 ( student);
        } 
        else if ( option.equalsIgnoreCase ( "MAIN")) 
        {
            System.out.println ( "Back to main menu");
            mainMenu ( student);
        } 
        else if ( option.equalsIgnoreCase ( "EXIT")) 
        {
            System.out.println ( "Goodbye!");
            return;
        } 
        else 
        {
            System.out.println ( "System Error! Please choose again!");
            filterAssignments ( student);
        }
    }

    ////////////////// Menu 8: Student - Filter Assignments Menu //////////////////
    public static void filterAssignmentsMenu8 ( Student student) 
    {
        Scanner sc = new Scanner ( System.in);

        System.out.println ( "What do you want to do?");
        System.out.println ( "1. View All Assignments");
        System.out.println ( "2. Complete an Assignment");
        System.out.println ( "MAIN: To go to the main menu");
        System.out.println ( "EXIT: To exit the program");

        String option = sc.nextLine();

        if ( option.equals ( "1")) 
        {
            viewAssignments ( student);
        } 
        else if ( option.equals ( "2")) 
        {
            completeAssignment ( student);
        } 
        else if ( option.equalsIgnoreCase ( "MAIN")) 
        {
            System.out.println ( "Back to main menu");
            mainMenu ( student);
        } 
        else if ( option.equalsIgnoreCase ( "EXIT")) 
        {
            System.out.println ( "Goodbye!");
            return;
        } 
        else 
        {
            System.out.println ( "System Error! Please choose again!");
            filterAssignmentsMenu8 ( student);
        }
    }
    ///////////////////////////////////////////////////////////////////////////////
    ////////////////// Staff Menu 1: Main Menu////////////////
    public static void staffMenu ()
    {
        Scanner sc = new Scanner ( System.in);

        System.out.println ( "===Staff Menu===" );
        System.out.println ( "What kind of Staff Member:" );
        System.out.println ( "1. Professor" );
        System.out.println ( "2. Department Head" );
        System.out.println ( "3. President" );
        System.out.println ( "Enter the option you want (EXIT to exit program): " );

        String option = sc.nextLine();

        if ( option.equals ( "1"))
        {
            staffLoginProfessor ();
        }
        else if ( option.equals ( "2"))
        {
            System.out.println ( "Login as Department Head" );
        }
        else if ( option.equals ( "3"))
        {
            System.out.println ( "Login as President" );
        }
        else if ( option.equalsIgnoreCase ( "EXIT"))
        {
            System.out.println ( "Goodbye!" );
            return;
        }
        else
        {
            System.out.println ( "System Error! Please choose again!" );
            staffMenu ();
        }
    }

    ////////////////// Satff Menu 2: Staff Login////////////////
    public static void staffLoginProfessor ()
    {
        Scanner sc = new Scanner ( System.in);
        System.out.println ( "===Staff - Login===" );
        System.out.println ( "Logging in as a Professor" );
        System.out.println ( "Enter your Staff ID (EXIT to exit program): " );

        String input = sc.nextLine();
        if ( input.equalsIgnoreCase ( "EXIT"))
        {
            System.out.println ( "Goodbye!" );
            return;
        }
        else
        {
            System.out.println ( "Professor [" + input + "] login successful!" );
            professorMainMenu ();
        }
    }

    ////////////////// Staff Menu 3: Professor Main Menu////////////////
    public static void professorMainMenu ()
    {
        Scanner sc = new Scanner ( System.in);

        System.out.println ( "===Professor - Main Menu===" );
        System.out.println ( "What do you want to do?" );
        System.out.println ( "1. View Courses" );
        System.out.println ( "2. View Department" );
        System.out.println ( "EXIT: To exit the program" );
        System.out.println ( "MAIN: To go to the main menu" );

        String option = sc.nextLine();

        if ( option.equals ( "1"))
        {
            professorViewCourses ();
        }
        else if ( option.equals ( "2"))
        {
            professorViewDepartment ();
        }
        else if ( option.equalsIgnoreCase ( "EXIT"))
        {
            System.out.println ( "Goodbye!" );
            return;
        }
        else if ( option.equalsIgnoreCase ( "MAIN"))
        {
            System.out.println ( "Back to main menu" );
            mainMenu ( student); 
        }
        else
        {
            System.out.println ( "System Error! Please choose again!" );
            professorMainMenu ();
        }
    }

    ////////////////// Satff Menu 4: Professor - View Department////////////////
    public static void professorViewDepartment ()
    {
        Scanner sc = new Scanner ( System.in);

        System.out.println ( "===Professor - View Department===" );
        System.out.println ( "Department:" );
        System.out.println ( "(Display Department Information)" );

        System.out.println ( "Enter the option you want:" );
        System.out.println ( "EXIT: To exit the program" );
        System.out.println ( "MAIN: To go to the main menu" );

        String option = sc.nextLine();
        if ( option.equalsIgnoreCase ( "EXIT"))
        {
            System.out.println ( "Goodbye!" );
            return;
        }
        else if ( option.equalsIgnoreCase ( "MAIN"))
        {
            System.out.println ( "Back to main menu" );
            mainMenu ( student); 
        }
        else
        {
            System.out.println ( "System Error! Please choose again!" );
            professorViewDepartment ();
        }
    }

    ////////////////// Satff Menu 5: Professor - View Courses////////////////
    public static void professorViewCourses ()
    {
        Scanner sc = new Scanner ( System.in);

        System.out.println ( "===Professor - View Courses===" );
        System.out.println ( "Your Courses:" );
        System.out.println ( "(Display Courses as options)" );

        System.out.println ( "Enter the option you want:" );
        System.out.println ( "EXIT: To exit the program" );
        System.out.println ( "MAIN: To go to the main menu" );

        String option = sc.nextLine();

        if ( option.equalsIgnoreCase ( "EXIT"))
        {
            System.out.println ( "Goodbye!" );
            return;
        }
        else if ( option.equalsIgnoreCase ( "MAIN"))
        {
            System.out.println ( "Back to main menu" );
            mainMenu ( student); 
        }
        else
        {
            professorCourseChosen ();
        }
    }

    ////////////////// Staff Menu 6: Professor - Course Chosen////////////////
    public static void professorCourseChosen ()
    {
        Scanner sc = new Scanner ( System.in);

        System.out.println ( "===Professor - Course Chosen===" );
        System.out.println ( "What do you want to do with this course?" );
        System.out.println ( "1. View Students" );
        System.out.println ( "2. View Assignments" );
        System.out.println ( "EXIT: To exit the program" );
        System.out.println ( "MAIN: To go to the main menu" );

        String option = sc.nextLine();

        if ( option.equals ( "1"))
        {
            professorViewStudents ();
        }
        else if ( option.equals ( "2"))
        {
            professorViewAssignments ();
        }
        else if ( option.equalsIgnoreCase ( "EXIT"))
        {
            System.out.println ( "Goodbye!" );
            return;
        }
        else if ( option.equalsIgnoreCase ( "MAIN"))
        {
            System.out.println ( "Back to main menu" );
            mainMenu ( student); 
        }
        else
        {
            System.out.println ( "System Error! Please choose again!" );
            professorCourseChosen ();
        }
    }

    ////////////////// Staff Menu 7: Professor - View Students////////////////
    public static void professorViewStudents ()
    {
        Scanner sc = new Scanner ( System.in);

        System.out.println ( "===Professor - View Students===" );
        System.out.println ( "Here are the students for this course:" );
        System.out.println ( "(Display Students)" );

        System.out.println ( "What do you want to do?" );
        System.out.println ( "1. Add Student" );
        System.out.println ( "2. Remove Student" );
        System.out.println ( "EXIT: To exit the program" );
        System.out.println ( "MAIN: To go to the main menu" );

        String option = sc.nextLine();

        if ( option.equals ( "1"))
        {
            professorAddStudent ();
        }
        else if ( option.equals ( "2"))
        {
            professorRemoveStudent ();
        }
        else if ( option.equalsIgnoreCase ( "EXIT"))
        {
            System.out.println ( "Goodbye!" );
            return;
        }
        else if ( option.equalsIgnoreCase ( "MAIN"))
        {
            System.out.println ( "Back to main menu" );
            mainMenu ( student); 
        }
        else
        {
            System.out.println ( "System Error! Please choose again!" );
            professorViewStudents ();
        }
    }

    ////////////////// Staff Menu 8: Professor - Add Student////////////////
    public static void professorAddStudent ()
    {
        Scanner sc = new Scanner ( System.in);

        System.out.println ( "===Professor - Add Student===" );
        System.out.println ( "Which student do you want to add:" );
        System.out.println ( "(Display all students NOT currently in the course)" );

        System.out.println ( "Enter the option you want:" );
        System.out.println ( "EXIT: To exit the program" );
        System.out.println ( "MAIN: To go to the main menu" );

        String option = sc.nextLine();
        if ( option.equalsIgnoreCase ( "EXIT"))
        {
            System.out.println ( "Goodbye!" );
            return;
        }
        else if ( option.equalsIgnoreCase ( "MAIN"))
        {
            System.out.println ( "Back to main menu" );
            mainMenu ( student); 
        }
        else
        {
            System.out.println ( "Student added!" );
        }
    }

    ////////////////// Staff Menu 9: Professor - Remove Student////////////////
    public static void professorRemoveStudent ()
    {
        Scanner sc = new Scanner ( System.in);

        System.out.println ( "===Professor - Remove Student===" );
        System.out.println ( "Which student do you want to remove:" );
        System.out.println ( "(Display all students currently in the course)" );

        System.out.println ( "Enter the option you want:" );
        System.out.println ( "EXIT: To exit the program" );
        System.out.println ( "MAIN: To go to the main menu" );

        String option = sc.nextLine();
        if ( option.equalsIgnoreCase ( "EXIT"))
        {
            System.out.println ( "Goodbye!" );
        }
        else if ( option.equalsIgnoreCase ( "MAIN"))
        {
            System.out.println ( "Back to main menu" );
            mainMenu ( student); 
        }
        else
        {
            System.out.println ( "Student removed!" );
        }
    }

    ////////////////// Staff Menu 10: Professor - View Assignments////////////////
    public static void professorViewAssignments ()
    {
        Scanner sc = new Scanner ( System.in);

        System.out.println ( "===Professor - View Assignments===" );
        System.out.println ( "Here are the assignments for this course:" );
        System.out.println ( "(Display Assignments)" );

        System.out.println ( "What do you want to do?" );
        System.out.println ( "1. Add Assignment" );
        System.out.println ( "2. Remove Assignment" );
        System.out.println ( "3. Grade Assignment" );
        System.out.println ( "EXIT: To exit the program" );
        System.out.println ( "MAIN: To go to the main menu" );

        String option = sc.nextLine();

        if ( option.equals ( "1"))
        {
            professorAddAssignmentPart1 ();
        }
        else if ( option.equals ( "2"))
        {
            professorRemoveAssignment ();
        }
        else if ( option.equals ( "3"))
        {
            professorGradeAssignmentPart1 ();
        }
        else if ( option.equalsIgnoreCase ( "EXIT"))
        {
            System.out.println ( "Goodbye!" );
        }
        else if ( option.equalsIgnoreCase ( "MAIN"))
        {
            System.out.println ( "Back to main menu" );
            mainMenu ( student); 
        }
        else
        {
            System.out.println ( "System Error! Please choose again!" );
            professorViewAssignments ();
        }
    }

    ////////////////// Staff Menu 11: Professor - Add Assignment (Part 1)////////////////
    public static void professorAddAssignmentPart1 ()
    {
        Scanner sc = new Scanner ( System.in);

        System.out.println ( "===Professor - Add Assignment (Part 1)===" );
        System.out.println ( "Enter the name of the assignment:" );
        System.out.println ( "EXIT: To exit the program" );
        System.out.println ( "MAIN: To go to the main menu" );

        String input = sc.nextLine();
        if ( input.equalsIgnoreCase ( "EXIT"))
        {
            System.out.println ( "Goodbye!" );
            return;
        }
        else if ( input.equalsIgnoreCase ( "MAIN"))
        {
            System.out.println ( "Back to main menu" );
            mainMenu ( student); 
        }
        else
        {
            System.out.println ( "Assignment name set: " + input );
            professorAddAssignmentPart2 ();
        }
    }

    ////////////////// Staff Menu 12: Professor - Add Assignment (Part 2)////////////////
    public static void professorAddAssignmentPart2 ()
    {
        Scanner sc = new Scanner ( System.in);

        System.out.println ( "===Professor - Add Assignment (Part 2)===" );
        System.out.println ( "Enter the due date:" );
        System.out.println ( "EXIT: To exit the program" );
        System.out.println ( "MAIN: To go to the main menu" );

        String input = sc.nextLine();
        if ( input.equalsIgnoreCase ( "EXIT"))
        {
            System.out.println ( "Goodbye!" );
            return;
        }
        else if ( input.equalsIgnoreCase ( "MAIN"))
        {
            System.out.println ( "Back to main menu" );
            mainMenu ( student); 
        }
        else
        {
            System.out.println ( "Assignment due date set: " + input );
            System.out.println ( "Assignment added successfully!" );
        }
    }

    ////////////////// Staff Menu 13: Professor - Remove Assignment////////////////
    public static void professorRemoveAssignment ()
    {
        Scanner sc = new Scanner ( System.in);

        System.out.println ( "===Professor - Remove Assignment===" );
        System.out.println ( "Which assignment do you want to remove:" );
        System.out.println ( "(Display all the assignments for this course)" );

        String input = sc.nextLine();
        if ( input.equalsIgnoreCase ( "EXIT"))
        {
            System.out.println ( "Goodbye!" );
            return;
        }
        else if ( input.equalsIgnoreCase ( "MAIN"))
        {
            System.out.println ( "Back to main menu" );
            mainMenu ( student); 
        }
        else
        {
            System.out.println ( "Assignment removed!" );
        }
    }

    ////////////////// Staff Menu 14: Professor - Grade Assignment (Part 1)////////////////
    public static void professorGradeAssignmentPart1 ()
    {
        Scanner sc = new Scanner ( System.in);

        System.out.println ( "===Professor - Grade Assignment (Part 1)===" );
        System.out.println ( "Which assignment do you want to grade:" );
        System.out.println ( "(Display all the NOT graded assignments for this course)" );

        String input = sc.nextLine();
        if ( input.equalsIgnoreCase ( "EXIT"))
        {
            System.out.println ( "Goodbye!" );
            return;
        }
        else if ( input.equalsIgnoreCase ( "MAIN"))
        {
            System.out.println ( "Back to main menu" );
            mainMenu ( student); 
        }
        else
        {
            System.out.println ( "Assignment chosen: " + input );
            professorGradeAssignmentPart2 ();
        }
    }

    ////////////////// Staff Menu 15: Professor - Grade Assignment (Part 2)////////////////
    public static void professorGradeAssignmentPart2 ()
    {
        Scanner sc = new Scanner ( System.in);

        System.out.println ( "===Professor - Grade Assignment (Part 2)===" );
        System.out.println ( "Here are the results of the grading:" );
        System.out.println ( "(Display all the students with their grade for this assignment)" );

        System.out.println ( "Enter the option you want:" );
        System.out.println ( "EXIT: To exit the program" );
        System.out.println ( "MAIN: To go to the main menu" );

        String input = sc.nextLine();
        if ( input.equalsIgnoreCase ( "EXIT"))
        {
            System.out.println ( "Goodbye!" );
            return;
        }
        else if ( input.equalsIgnoreCase ( "MAIN"))
        {
            System.out.println ( "Back to main menu" );
            mainMenu ( student); 
        }
        else
        {
            System.out.println ( "Grades recorded!" );
        }
    }
}
