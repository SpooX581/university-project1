import java.util.ArrayList;

public class Professor {
    private String name;
    private ArrayList<Course> courses;

    Professor(String name){
        this.name = name;
        courses = new ArrayList<Course>();
    }


    // Getter & Setter

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<Course> getCourses(){
        return courses;
    }

    public void setCourses(ArrayList<Course> courses){
        this.courses = courses;
    }
}