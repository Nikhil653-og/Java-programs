import java.util.Scanner;
public class test16 {
    public class car
    {
        final int max_speed = 150;
        int speed = 120;

    }
    public class toyota extends car
    {
        public void display(){

        System.out.println(max_speed);
        //max_speed+=40;
        System.out.println(max_speed);
        }
    }
    public static void main(String[] args) {
        System.out.println("Enter a number:");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
    }
}
