import java.util.Scanner;
import java.util.UUID;

public class Main 
{
    public static void main (String[] args) 
    {
        Scanner sc = new Scanner (System.in);

        System.out.println ("Please choose your school!");
        System.out.println ("1. San Jose State University");
        System.out.println ("2. Stanford University");
        System.out.println ("3. University of California, Berkeley");    
        System.out.println ("University of California, Davis");

        int choice = sc.nextInt();

        if (choice != 1)
        {
            System.out.println ("System Error! Please choose again!");
            return;
        }

        System.out.println ("Welcome to San Jose State University!");
        System.out.println ("Who is logging in?");
        System.out.println ("1. President (Staff)");
        System.out.println ("2. Department Head (Staff)");
        System.out.println ("3. Teacher (Staff)");
        System.out.println ("4. Student");

        int role = sc.nextInt();
        if (role == 1 )
        {
            String roleName = "President";
            presidentMenu(sc, roleName);
        }
        else if (role == 2)
        {
            String roleName = "Department Head";
            departmentMenu(sc, roleName);
        }
        else if (role == 3)
        {
            String roleName = "Teacher";
            teacherMenu(sc, roleName);
        }
        else if (role == 4)
        {
            String roleName = "Student";
            studentMenu(sc, roleName);
        }
        else 
        {
            System.out.println ("System Error! Please choose again!");
            return;     
        }
        sc.close();
    }

    public static void presidentMenu (Scanner sc, String rolenNme) {

    }

    public static void departmentMenu (Scanner sc, String roleName) {

    }

    //staff menu
    public static void staffMenu (Scanner sc, String roleName)
    {
        System.out.println ("User enters ID:");
        String idInput = sc.nextLine();
        UUID staffId = UUID.fromString(idInput);

        System.out.println ("Hello " + roleName + " [" + staffId + "]");
        System.out.println ("What do you want to do?");
        System.out.println ("1. Set location");
        System.out.println ("2. Set courses");       
        System.out.println ("3. Set teachers");
        System.out.println ("Please enter your choice: ");
        int choice = sc.nextInt();
        
        if (choice == 1)
        {
            System.out.println ("Enter new location: ");
            String newLocation = sc.nextLine();
            System.out.println (newLocation + "has been update!");
        }
        else if (choice == 2)
        {
            System.out.println ("Enter new courses: ");
            String newCourses = sc.nextLine();
            System.out.println (newCourses + "has been update!");
        }
        else if (choice == 3)
        {
            System.out.println ("Enter new teachers: ");
            String newTeachers = sc.nextLine();
            System.out.println (newTeachers + "has been update!");
        }
        else 
        {
            System.out.println ("System Error! Please choose again!");
            return;     
        }
    }

    //teacher menu
    public static void teacherMenu (Scanner sc, String roleName)
    {
        System.out.println ("User enters ID: ");
        String idInput = sc.nextLine();
        UUID staffId = UUID.fromString(idInput);

        System.out.println ("Hello " + roleName + " [" + staffId + "]");
        System.out.println ("What do you want to do?");
        System.out.println ("1. Add student to course");
        System.out.println ("2. Drop student from course");       
        System.out.println ("3. Set assignments");
        System.out.println ("Set grades");
        System.out.println ("Please enter your choice: ");
        int choice = sc.nextInt();
        
        if (choice == 1)
        {
            System.out.println ("Enter student ID: ");
            String teacherID = sc.nextLine();
            System.out.println (teacherID + "has been added!");
        }
        else if (choice == 2)
        {
            System.out.println ("Enter student ID: ");
            String studentID = sc.nextLine();
            System.out.println (studentID + "has been dropped!");
        }
        else if (choice == 3)
        {
            System.out.println ("Enter assignments name: ");
            String newAssignment = sc.nextLine();
            System.out.println (newAssignment  + "has been update!");
        }
        else if (choice == 4)
        {
            System.out.println ("Enter student ID: ");
            String studentID = sc.nextLine();
            System.out.println ("Enter grade: ");
            String grade = sc.nextLine();
            System.out.println ("Grade " + grade + " has been set for student " + studentID);
        }
        else 
        {
            System.out.println ("System Error! Please choose again!");
            return;     
        }
    }

    //student menu
    public static void studentMenu (Scanner sc, String roleName)
    {
        Student student;
        System.out.println ("User enters ID: ");
        String studentId = sc.nextLine();

        System.out.println ("Hello " + roleName + " [" + studentId + "]");
        System.out.println ("What do you want to do?");
        System.out.println("1. View all courses");
        System.out.println ("2. Enroll course");
        System.out.println ("3. Drop course");       
        System.out.println ("4. View grade");
        System.out.println ("Please enter your choice: ");
        int choice = sc.nextInt();
        
        if (choice == 1)
        {
            System.out.println ("You have been enrolled in the following courses: ");
            if ( student.getCourses().isEmpty()){
                System.out.println("No courses enrolled.");
            } 
            else 
            {
                for (Course course : student.getCourses())
                {
                    System.out.println(" - " + course.getCourseName());
                }
            }   
        }
        else if (choice == 2)
        {
            System.out.println ("Enter course name: ");
            Course courseName = sc.nextLine();
            student.enrollCourse (courseName); 
            System.out.println (courseName + "has been enrolled!");
        }
         else if (choice == 2)
        {
            System.out.println ("Enter course name: ");
            Course courseName = sc.nextLine();
            student.enrollCourse (courseName); 
            
            for (Course course : student.getCourses())
            {
                if (course.getCourseName().equals(courseName))
                {
                    student.dropCourse(course);
                    System.out.println (courseName + "has been dropped!");
                    return;
                }
            System.out.println ("Course not found in your enrolled courses.");
            }
        }
        else if (choice == 3)
        {
            System.out.println ("Your GPA is: " + student.getGpa());
        }
        else 
        {
            System.out.println ("System Error! Please choose again!");
            return;     
        }
    }
    

    
}
