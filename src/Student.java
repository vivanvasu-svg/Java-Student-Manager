public class Student {
    private int id;
    private String name;
    private double gpa;
    private String course;

    public Student(int id, String name, double gpa, String course) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
        this.course = course;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + gpa + "," + course;
    }
}
