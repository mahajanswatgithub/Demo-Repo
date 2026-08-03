public class FiboRecursion {
    public static void printSeries(int a,int b,int n)
    {
        if(n==0)
        {
           return;
        }
        int c = a+b;
        System.out.print(c+" ");
        printSeries(b,c,n-1);
    }
    public static void main(String[] args) 
    {
        int n = 10;
        int a = 0;
        int b = 1;
        System.out.print(a+" "+b);
        printSeries(a,b,n-2);
    }
}