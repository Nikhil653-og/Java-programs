class Demo{
    public static void main(String []args)
    {
        System.out.println("Hello world");
    }
    int sum=0;
    public  void sumcalc()
    {
        for(int i=0;i<10;i++)
        {
            sum=sum+i;
        }
        System.err.println(sum);
    }
    sumcalc();
}