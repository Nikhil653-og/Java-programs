class student {

    String name;
    int age;

    // Constructor 1
    student() {
        name = "Unknown";
        age = 0;
    }

    // Constructor 2
    student(String n) {
        name = n;
        age = 0;
    }

    // Constructor 3
    student(String n, int a) {
        name = n;
        age = a;
    }
    student(student s)
    {
       name=s.name.concat(" ++");
       age=s.age+10;
    }
}
public class test7 {
    public static void main(String[] args) {
        student s = new student("name",30);
        student s2 = new student();
        student s3 = new student("hello");
        student s4 = new student(s3);
        System.out.println(s.age+" "+s.name);
        System.out.println(s2.age+" "+s2.name);
        System.out.println(s3.age+" "+s3.name);
         System.out.println(s4.age+" "+s4.name);
    }
}
