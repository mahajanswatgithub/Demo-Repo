package SortingAlorithm;
public class BubbleSort {
    public static void main(String[] args) {
        int A[] = {5,3,1,2,4,6};

        int n = A.length;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n-i-1;j++)
            {
                if(A[j] > A[j+1])
                {
                    int temp = A[j];
                    A[j] = A[j+1];
                    A[j+1] = temp;
                }
            }
        }
        for(int i=0;i<n;i++)
        {
            System.out.print(A[i]+" ");
        }

    }
}
