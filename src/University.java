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

    public University(String name, String type, String location, double rating, President president)
    {
        this.name = name;
        this.type = type;
        this.departments = new ArrayList<>();
        this.location = location;
        this.rating = rating;
        this.president = president;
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
    public void setPresident (President President)
    {
        this.president = president;
    }

    //university - department - course - teacher
    public boolan checkTeacherExist(UUID teacherID)
    {
        for ( Department dep : departments)
        {}
    }
}
