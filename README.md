## Overview

The purpose of this program is to simulate a university affiliated login system for students and staff. There are three main components in this project that represent the university, which are the staff, student, and school. Each of them has their own menu, where they are able to add, remove, or submit elements based on their roles within the university.

## Design

The overall design of this project is focused on user interaction through different menus, whether they are staff or a student at the university. We organized the program into specific packages for modularity, which include school, staff, student, and main. The school package is structured based on real world systems, where there are departments, courses within them, and assignments that are given in those classes. By utilizing preloaded data, users are able to have access and manage different aspects of the university.

## Installation Instructions

Download the .jar file from the releases page.

Open terminal and change directory to the .jar file location. 

Run the command: java -jar university-CS151-Fall-2025.jar (or copy pathname to .jar file)

## Usage

Staff Menu

Purpose: Menu system for staff login (Professor, Department Head, President)
Main Menu: staffOptionsMenu() → choose role
Login: staffLoginMenu(role) → enter 9-digit Staff ID
Validation: Checks ID format and existence
Success: Redirects to role-specific menu
Professor → ProfessorMenus.professorMainMenu()
Department Head → DepartmentHeadMenu.departmentHeadMainMenu()
President → PresidentMenu.presidentMainMenu()
Failure: Shows error, asks to re-enter ID
Navigation: Can go back or to main menu anytime
Utility: formatProfessorInfo() → displays professor name and optionally ID

Department Head Menu

Purpose: Menu system for Department Heads to manage their department, professors, and courses
Main Menu: departmentHeadMainMenu() → options: View Department Info, Manage Professors, Manage Courses
View Department Info: viewDepartmentInfo() → shows department name, number of professors, number of courses
Manage Professors: manageProfessorsMenu() → options: Add Professor, Remove Professor, Assign Professor to Course
Add Professor: addProfessorMenu() → enter professor name to add
Remove Professor: removeProfessorMenu() → select professor to remove
Assign Professor to Course: selectCourseToAssignMenu() → choose course → assignProfessorToCourseMenu() → choose professor
Manage Courses: manageCoursesMenu() → options: Add Course, Remove Course
Add Course: addCourseMenu() → enter course name to add
Remove Course: removeCourseMenu() → select course to remove
Navigation: Can go back or to main menu anytime

Professor Menu

Start Program: Run in terminal or IDE → shows “Welcome to San Jose State University!”
Login Selection: Choose who is logging in: Staff, Current Student, New Student → type number and press Enter
Exit: Type EXIT anytime to close the program
Staff Options:
Select role: Professor, Department Head, President
Enter 9-digit Staff ID → name and ID displayed
Professor Menu:
Options: View Courses, View Department
Use numbers to select options
Viewing & Managing Courses:
Select a course → manage it
Options: Manage Students, Manage Assignments
Managing Students:
View students in course
Options: Add a Student, Remove a Student
Use BACK to return
Managing Assignments:
Options: Add Assignment, Remove Assignment, Grade Assignment
Add Assignment: Enter name, max score (<100), due date (YYYY-MM-DD, within 60 days)
Remove Assignment: Select assignment number to delete
Grade Assignment: Only if assignments exist
Use BACK to return
Viewing Department:
Shows Department Name, Department Head, Number of Professors
Navigation Commands:
MAIN → main menu
BACK → previous menu
EXIT → exit program completely

Student Menu

Create New Student: Enter name → if valid, go to Student Main Menu
Current Student Login: Enter student ID → if valid, go to Student Main Menu
Student Main Menu:
Displays student info
Options: View Assignments, View Courses
View Courses:
Shows all courses student is enrolled in
Option: Drop Course → choose course to drop
View Assignments:
Shows all assignments for student
Options: Complete an Assignment, Filter/Sort Assignments
Complete an Assignment:
Shows assignments not yet submitted
Choose assignment to submit
Filter/Sort Assignments:
Options: By Course, By Nearest Due Date, By Graded, Clear Filters
MAIN → main menu
BACK → previous menu
EXIT → exit program completely

President Menu

Purpose: Menu system for the President to view and manage university departments
Main Menu: presidentMainMenu() → options: View Departments, Manage Departments
View Departments:
viewDepartmentsMenu() → shows all departments with:
Department Name
Department Head
Number of Professors
Number of Courses
Manage Departments:
manageDepartmentsMenu() → options: Add Department, Remove Department
Add Department:
addDepartmentMenu() → enter department name and department head name → creates new department and department head
Remove Department:
removeDepartmentMenu() → select department to remove → removes department, its professors, and courses
Navigation:
MAIN → main menu
BACK → previous menu
EXIT → exit program completely

## Contributions

university-CS151-Fall-2025

        exceptions: Thi

        main
            Main: Kaelen, Jordan, Thi

        school
            Assignment: Kaelen, Tristan
            Course: Kaelen, Tristan, Thi
            Department: Tristan
            University: Jordan, Thi

        staff
            CourseManager: Jordan
            Staff: Tristan
            StaffMenu: Kaelen, Tristan, Jordan

        staff.departmentHead
            DepartmentHead: Tristan, Thi
            DepartmentHeadMenu: Kaelen, Tristan, Jordan, Thi

        staff.president
            President: Tristan
            PresidentMenu: Kaelen, Tristan, Jordan

        staff.professor
            Professor: Kaelen, Tristan
            ProfessorMenus: Kaelen, Tristan, Jordan

        student
            Student: Kaelen, Jordan
            StudentAssignment: Jordan
            StudentMenus: Kaelen, Jordan, Thi
