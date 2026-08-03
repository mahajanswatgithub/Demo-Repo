import java.util.*;
public class Duplicate {
    public static void main(String[] args) {
        int A[] = {1,2,3,4,4,5,5,6,6,6};
        int n = A.length;

        for(int i=1;i<n;i++)
        {
            if(A[i-1] != A[i])
            {
                System.out.println(A[i-1]);
            }
        }
        System.out.println(A[n-1]);
     
    }
}
