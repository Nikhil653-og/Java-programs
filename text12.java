import java.util.HashSet;
public class text12 {
    public static  boolean isAnagram(String s, String t) {
        HashSet<Character> unique_set_s = new HashSet<>();
        HashSet<Character> unique_set_t = new HashSet<>();
        int unique = 0;
        for(char c:s.toCharArray())
        {
            unique_set_s.add(c);
        }
        for(char c:t.toCharArray())
        {
            unique_set_t.add(c);
        }
        for(char c:s.toCharArray())
        {
            if(unique_set_s.contains(c)&&unique_set_t.contains(t))
            {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        
    }
}
