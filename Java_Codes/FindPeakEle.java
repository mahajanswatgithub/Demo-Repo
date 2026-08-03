public class FindPeakEle {
    public static void main(String args[])
    {
        int A[] = {1,2,1,3,5,6,4};
        int n = A.length;
        int l = 0;
        int r = n-1;
        while(l < r)
        {
            int mid = (l+r)/2;
            if(A[mid] > A[mid+1])
            {
                r = mid;
            }
            else{
                l = mid+1;
            }
        }
        System.out.print("Ele : "+ A[l]+" , "+"Index : "+ l);
        
    }
}
