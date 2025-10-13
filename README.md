## Overview

The purpose of this program is to simulate a university affiliated login system for students and staff. There are three main components in this project that represent the university, which are the staff, student, and school. Each of them has their own menu, where they are able to add, remove, or submit elements based on their roles within the university.

## Design

The overall design of this project is focused on user interaction through different menus, whether they are staff or a student at the university. We organized the program into specific packages for modularity, which include school, staff, student, and main. The school package is structured based on real world systems, where there are departments, courses within them, and assignments that are given in those classes. By utilizing preloaded data, users are able to have access and manage different aspects of the university.

## Installation Instructions

Download the .jar file from the releases page.

Open terminal and change directory to the .jar file location.

Run the command: java -jar \*.jar

## Usage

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
