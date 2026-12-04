class student{
    int roll;
    String name;
    student(String name)
    {
        this.name=name;
    }
}
public class test8 {
    static void display(student s)
    {
        System.out.println(s.roll+" "+s.name);
    }
    public static void main(String[] args) {
        student s = new student("Haaland");
        s.roll=9;
        display(s);
        System.out.println(s.name+" "+s.roll);
    }
}
