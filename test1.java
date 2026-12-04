import java.lang.reflect.Array;
import java.util.Arrays;

public class test1 {
    public static void main(String[] args) {
        String str2="hola";
        String str1[] = {"hello"};
        String[] str = {"hello","cs","students"};
        System.out.println(str1[0]);
        System.out.println(Arrays.toString(str));    
        System.out.println("str2:"+str2);
        System.out.println(str2.concat(" Whatsupp"));
        System.out.println(str2.compareTo("hoareyou"));
    }
}
