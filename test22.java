class bankAcc{
    private double bal = 10000;
    private double interestIncrement(double amount)
    {
        amount = amount+ 0.1*amount;
        return  amount;
    }
    public double withdraw(double amount)
    {
        if(amount>0 && bal>0)
        {
            bal = bal-amount;
        }
        return bal;
    }
}
public class test22 {
    public static void main(String[] args) {
        bankAcc b1 = new bankAcc();
        
        System.out.println(b1.withdraw(200));
    }
}
