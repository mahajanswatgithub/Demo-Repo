package SortingAlorithm;
public class InsertionSort {
    public static void main(String[] args) {
        int A[] = {5,3,1,2,4,6};

        int n = A.length;

        for(int i=1;i<n;i++)
        {
            int j=i-1;
            int val = A[i];
            while(j>=0 && A[j] > val)
            {
                A[j+1] = A[j];
                j--;
            }
            A[j+1] = val;
        }
        for(int i=0;i<n;i++)
        {
            System.out.print(A[i]+" ");
        }
    }
}
