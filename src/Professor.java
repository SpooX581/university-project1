import java.util.ArrayList;

public class Professor extends Staff {
    private ArrayList<Course> courses;

    Professor(String name){
        super(name, 3);
        this.courses = new ArrayList<Course>();
    }

    // Getter & Setter
    public ArrayList<Course> getCourses(){
        return this.courses;
    }

    public void setCourses(ArrayList<Course> courses){
        this.courses = courses;
    }
}