import mypack.myPackage;
import java.util.Scanner;
public class test33 {
    public static void main(String[] args) {
        myPackage obj = new myPackage();
        obj.display();
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String name = sc.nextLine();
        System.out.println(name);
        sc.close();
    }
}
