public class test19 {
    /*public static void main(String[] args) {
        int age = 15;

        if (age < 18) {
            throw new ArithmeticException("Not eligible");
        }
    }
    */
   public static void main(String[] args) {
        try {
            // If age is less than 18, throw an exception with a custom message
            int a=10,b=0;
            if(b==0)
            {
                throw new ArithmeticException("Division by Zero");
            }
        }
        catch (ArithmeticException e) {
            // e.getMessage() extracts the text ("Not eligible to vote!") from the exception
            System.out.println("Caught an exception: " + e.getMessage());
        }
        System.out.println("hello ");
    }
}