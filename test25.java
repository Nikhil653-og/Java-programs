public class test25 {
    public static void main(String[] args) {
        int a=5,b=0,c=-1;
        int[] arr = {3,7,11,2,4,5};
        try{
            System.out.println(a/b);
            System.out.println(arr[c]);
        }
        catch(ArithmeticException e)
        {
            System.out.println("Cannot divide by 0");
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Invalid index");
        }
        catch(Exception e)
        {
            System.out.println("Some other error");
        }
    }
}
