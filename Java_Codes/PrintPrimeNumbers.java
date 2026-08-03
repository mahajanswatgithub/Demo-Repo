public class PrintPrimeNumbers {
    public static boolean isPrime(int ele)
    {
        if(ele<=1)
        {
            return false;
        }
        for(int i=2;i*i<=ele;i++)
        {
            if(ele%i==0)
            {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {

       int A[] = {1,2,3,4,5,6};
       int n = A.length;
       for(int ele : A)
       {
            if(isPrime(ele))
            {
                System.out.println(ele);
            }
       }
    }
}
