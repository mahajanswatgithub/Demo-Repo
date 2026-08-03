public class Pair {
    public static void main(String[] args) {
        int A[] = {1,2,3,4,5,6};
        int tar = 7;
        int n = A.length;
        int i=0;
        int j=n-1;
        while(i<j)
        {
            if(A[i]+A[j] < tar)
            {
                i++;
            }
            else if(A[i]+A[j] > tar)
            {
                j--;
            }
            else
            {
                System.out.println(A[i]+" "+A[j]);
                i++;
                j--;
            }
          
        }
    }
}
