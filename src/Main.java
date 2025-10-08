import java.util.Scanner;
import java.util.UUID;

public class Main 
{
    //////////////////Menu 1: main menu
    public static void mainMenu () 
    {
        Scanner sc = new Scanner (System.in);

        System.out.println ("Welcome to San Jose State University!");
        System.out.println ("Who is logging in?");
        System.out.println ("1. Staff");
        System.out.println ("2. Student");    
        System.out.println ("3. Create a new account");
        System.out.println ("Please enter your option (EXIT to exit program): ");

        String option = sc.nextLine();

        if (option.equals ( "1"))
        {
            staffMenu();
            mainMenu();
        }
        else if (option.equals ( "2"))
        {
            studentLogin();
            mainMenu();
        }
        else if (option.equals ( "3"))
        {
            System.out.println ( "System Error! Please choose again!");
            mainMenu();
        }
        else if (option.equalsIgnoreCase ( "EXIT"))
        {
            System.out.println ( "Goodbye!");
            sc.close();
            return;
        }
        else
        {
            System.out.println ( "System Error! Please choose again!");
            return;
        }
    }

        /////////////////Menu 2: Student Log in/////////////////
        public static void studentLogin ()
        {
            Scanner sc = new Scanner (System.in);
            System.out.println ( "===Student Log in===");
            System.out.println ( "Enter your Student ID (or EXIT to exit program): ");

            String studentId = sc.nextLine();

            if ( studentId.equalsIgnoreCase( "EXIT"))
            {
                System.out.println ( "Goodbye!");
                sc.close();
                return;
            }
            else                            //student demo if need
            {
                System.out.println ( "Login successful!");
                System.out.println ( "Student [" + id + "]");
                studentMainMenu();
            }
        }
        
        /////////////////Menu 3: Student Main Menu/////////////////
        public static void studentMainMenu ()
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
                viewAssignments(student);
                studentMainMenu(student);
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
            else if ( option.equalsIgnoreCase( "EXIT"))
            {
                System.out.println ( "Goodbye!");
                sc.close ();
                return;
            }
            else if ( option.equalsIgnoreCase( "MAIN"))
            {
                System.out.println ( "Back to main menu");
                mainMenu ();
            }
            else
            {
                System.out.println ( "System Error! Please choose again!");
                studentMainMenu ( student);
            }
        }

        /////////////////Menu 4: Student - View Assignments/////////////////
         public static void viewAssignments ( Student student)
         {
            Scanner sc = new Scanner (System.in);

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

            if ( option.equals ("1")) 
            {
                completeAssignment ( student);
            } 
            else if ( option.equals ( "2")) 
            {
                filterAssignments ( student);
            } 
            else if ( option.equalsIgnoreCase ( "MAIN")) 
            {
                System.out.println ( "Back to main menu");
                mainMenu ();
            } 
            else if ( option.equalsIgnoreCase ( "EXIT")) 
            {
                System.out.println ( "Goodbye!");
                sc.close ();
                return;
            } 
            else 
            {
                System.out.println ( "System Error! Please choose again!");
                viewAssignments ( student);
            }
        }
           
        /////////////////Menu 5: Student - Complete Assignment/////////////////
        public static void completeAssignment ( String[] assignments)
        {
            System.out.println ( "Which assignment do you want to complete?");
            for ( int i = 0; i < assignments.length; i++)
            {
                System.out.println ( (i+1) + ". " + assignments[i]);
            }
            
            String input = sc.nextLine();
            if ( input.equalsIgnoreCase ( "EXIT"))
            {
                System.out.println ( "Goodbye!");
                return;
            }
            else if ( input.equalsIgnoreCase ( "MAIN"))
            {
                System.out.println ( "Back to main menu");
                mainMenu ();
            }
            else 
            {
                for ( int i = 0; i < assignments.length; i++)
                    {
                        Asssignment assignment = assignments.get(i);
                        if ( !a.isSubmitted())
                        {
                            System.out.println ( (i+1) + ". " + assignment.getTitle());         
                            System.out.println ( "Due: " + assignment.getDueDate());


            
            







    

    
}
