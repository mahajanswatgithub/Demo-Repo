public class ProductOfArrayExceptSelf {
    public static void main(String[] args) 
    {
        int A[] = {1,2,3,4};
        int n = A.length;
        // int prod=1;
        // for(int i=1;i<A.length;i++)
        // {
        //     prod*=A[i];
        // }
        // int result[]=new int[A.length];
        // for(int i=0;i<A.length;i++)
        // {
        //     result[i] = prod/A[i];
        // }
        // for(int i=0;i<A.length;i++)
        // {
        //     System.out.print(result[i]+" ");
        // }

        int left[] = new int[n];
        int right[] = new int[n];
        left[0] = 1;
        for(int i=1;i<n;i++)
        {
            left[i] = left[i-1] * A[i-1];
        }
        right[n-1] = 1;
        for(int i=n-2;i>=0;i--)
        {
            right[i] = right[i+1] * A[i+1];
        }
        int ans[] = new int[n];
        for(int i=0;i<n;i++)
        {
            ans[i] = left[i] * right[i];
        }
        for(int i=0;i<n;i++)
        {
            System.out.print(ans[i] +" ");
        }
    }
    
}
