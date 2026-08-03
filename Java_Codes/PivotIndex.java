public class PivotIndex {
    public static void main(String args[])
    {
        int A[] = {1,7,3,6,5,6};
        int n = A.length;
        int sum = 0;
        for(int i=0;i<n;i++)
        {
            sum+=A[i];
        }

        int lsum=0;
        int rsum=sum;
        for(int i=0;i<n;i++)
        {
            lsum+=A[i];
            if(lsum==rsum)
            {
                System.out.println(i);
                return;
            }
            rsum-=A[i];
        }
    }
}
