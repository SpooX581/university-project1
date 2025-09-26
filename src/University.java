/*public class University {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
    }
}*/

import java.util.*;

public class University
{
    private String name;
    private String type;
    private List <Department> departments;
    private String location;
    private double rating;
    private President president;

    private List<Professor> professors;
    private List<Course> courses;

    public University(String name, String type, String location, double rating, President president)
    {
        this.name = name;
        this.type = type;
        this.departments = new ArrayList<>();
        this.location = location;
        this.rating = rating;
        this.president = president;

        this.professors = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    public String getName() 
    {
        return name;
    }
    public void setName(String name) 
    {
        this.name = name;
    }
    
    public String getType() 
    {
        return type;
    }
    public void setType(String type) 
    {
        this.type = type;
    }

    public List <Department> getDepartments ()
    {
        return departments;
    }
    public void setDepartments (List <Department> departments)
    {
        this.departments = departments;
    }

    public String getLocation()
    {
        return location;
    }
    public void setLocation(String location)
    {
        this.location = location;
    }

    public double getRating()
    {
        return rating;
    }
    public void setRating(double rating)
    {
        this.rating = rating;
    }

    public President getPresident()
    {
        return president;
    }
    public void setPresident (President president)
    {
        this.president = president;
    }

    //university - department - course - Professor
    public boolean checkProfessorExist(UUID ProfessorID)
    {
        for ( Department dep : departments)
        {
            for ( Course cou : dep.getCourses())
            { 
                for ( Professor prof : cou.getProfessors())
                {
                    if (prof.getId().equals(ProfessorID))
                    {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean checkDepartmentExist(UUID departmentID)
    {
        for ( Department dep : departments)
        {
            if (dep.getId().equals(departmentID))
            {
                return true;
            }
        }
        return false;
    }

    public boolean checkCourseExist(UUID courseID)
    {
        for ( Department dep : departments)
        {
            for ( Course cou : dep.getCourses())
            { 
                if (cou.getId().equals(courseID))
                {
                    return true;
                }
            }
        }
        return false;
    }

    //getALL
     public List <Professor> getAllProfessors()
    {
        List <Professor> allProfessors = new ArrayList<>();
        for ( Department dep : departments)
        {
            for ( Course cou : dep.getCourses())
            { 
                for ( Professor prof : cou.getProfessors())
                {
                    allProfessors.add(prof);
                }
            }
        }
        return allProfessors;
    }

     public List <Course> getAllCourses()
    {
        List <Course> allCourses = new ArrayList<>();
        for ( Department dep : departments)
        {
            for ( Course cou : dep.getCourses())
            { 
                    allCourses.add(cou);
         }
        return allCourses;
        }
    
    }
}



    

    

