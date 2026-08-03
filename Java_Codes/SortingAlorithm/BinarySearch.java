package SortingAlorithm;

public class BinarySearch {
    public static int findNum(int A[],int i,int j,int x)
    {
        
        while(i<=j)
        {
            int mid = (i+j)/2;
            if(A[mid]==x)
            {
                return mid;
            }
            else if(A[mid] > x)
            {
                j=mid-1;
            }
            else
            {
                i=mid+1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int A[] = {2,3,4,10,40};
        int n = A.length;
        int x = 2;

        int res = findNum(A,0,n-1,x);
        if(res==-1)
        {
            System.out.println("Not Found "+ res);
        }
        else{
            System.out.println("Found " + res);
        }

    }
    
}
