public class test5 {
    int mymethod(int x)
    {
        return 3*x;
    }
    public static void main(String[] args) {
        test5 myobj = new test5();
        int result = myobj.mymethod(4);
        System.out.println(result);
    }
}
