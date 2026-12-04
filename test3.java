public class test3 {
    public static int[] sort(int[] arr)
    {
        int n=arr.length;
        for(int i=0;i<n-1;i++)
        {
            for(int j=0;j<n-i-1;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    int temp = arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] arr = {3,19,22,5,27,35,8};
        for(int i=0;i<arr.length-1;i++)
        {
            System.out.println(arr[i]);
        }
        sort(arr);
        System.err.println("---");
         for(int i=0;i<arr.length-1;i++)
        {
            System.out.println(arr[i]);
        }
         System.err.println("---");
        for(int value:arr)
        {
            System.out.print(value+" ");
        }
        System.out.println("Arr:");
        System.out.println(arr);
    }
}
