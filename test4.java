import java.lang.reflect.Array;
import java.util.Arrays;

public class test4 {
    public static void main(String[] args) {
        String[] str = {"hello","apple","whatsapp","snapchats","snapshot","whereabouts"};
        for(String str1:str)
        {
            System.out.print(str1+" ");
        }
        System.out.println("---");
        Arrays.sort(str);
        for (String s : str) {
            System.out.print(s+" ");
        }
        System.out.print("toString()");
        Arrays.toString(str);
        int[] original = {1, 2, 3, 4};
        String str3 = Arrays.toString(original); // "[1, 2, 3, 4]"
        System.out.println("String form: " + str3);
        System.out.println(str[2].charAt(3));
        System.out.println(str[2].concat(" "+str[3]));
        
        for(String s: str)
        {
            if(s.contains("pp"))
            {
                System.out.println(s+" ");

            }
        }
        for(String s: str)
        {
            if(s.startsWith("wh"))
            {
                 System.out.println(s+" ");
            }
        }
        for(String s: str)
        {
            if(s.endsWith("ts"))
            {
                 System.out.println(s+" ");
            }
        }
          for(String s: str)
        {
            if(s.contains("c"))
            {
                 System.out.println(s+" ");
            }
        }
        System.out.println(str[2].indexOf('a'));
        System.out.println(str[2].substring(2,4).concat(str[3].substring(1,3)));
        System.out.println(str[3].replace('a','v'));
    }
}
