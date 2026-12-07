public class test26 {
    public static void main(String[] args) {
        try{
            System.out.println("Outer try");
            try{
                int result = 100/0;
            }
            catch(ArithmeticException e)
            {
                System.out.println("Inner exception: arithmetic");
            }
             System.out.println("Outer try continues");

        }
        catch(Exception e)
         {
             System.out.println("Outer excpetion");
            }
    }
}
