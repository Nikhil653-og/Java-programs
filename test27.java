public class test27 {
    static void AgeCheck(int n) throws ArithmeticException
    {
        if(n<18)
        {
            throw new ArithmeticException("Not eligible to vote");
        }
    }
    public static void main(String[] args) {
        int age = 13;
        try{
            AgeCheck(age);
        }
        catch(ArithmeticException e)
        {
            System.out.println("Exception catched:"+e.getMessage());
        }
        finally{
            if(age<18)
            {
                System.out.println("You need "+(18-age)+" Years to vote");
            }
        }
        System.out.println("Outer of try catch executed");
    }
}
