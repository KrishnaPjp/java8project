package Test2;

public class Student {

    private int id;
    private  String name;
    private  String adreess;
    private  double marks;


    public Student(int id, String name, String adreess, double marks) {
        this.id = id;
        this.name = name;
        this.adreess = adreess;
        this.marks = marks;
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

    public String getAdreess() {
        return adreess;
    }

    public void setAdreess(String adreess) {
        this.adreess = adreess;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", adreess='" + adreess + '\'' +
                ", marks=" + marks +
                '}';
    }
}
