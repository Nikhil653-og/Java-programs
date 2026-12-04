class obj{
    String str[];
    int n;
    static void find3(String s[])
    {
        for (String s1:s)
        {
            if(s1.startsWith("am"))
            {
                System.out.println(s1);
            }
        }
    }
    void find(String s[]){
            for(String s1:s){
                if(s1.contains("oo"))
                {
                    System.out.println(s1);
                }

            }
            find3(s);
        }
}
public class test10 {
        static void find(String s[]){
            for(String s1:s){
                if(s1.contains("oo"))
                {
                    System.out.println(s1);
                }
            }
        }
    public static void main(String[] args) {
        obj n1 = new obj();
        n1.str=new String[]{"hello","whatsupp","amazing","cool","amplitude","afternoon"};
    
        n1.find(n1.str);
    }

    
}
