package SortingAlorithm;
public class SelectionSort {
    public static void main(String[] args) {
        int A[] = {5,3,1,2,4,6};

        int n = A.length;
        for(int i=0;i<n;i++)
        {
            int minIdx = i;
            for(int j=i+1;j<n;j++)
            {
                if(A[minIdx] > A[j])
                {
                    minIdx = j;
                }
            }
            int temp = A[minIdx];
            A[minIdx] = A[i];
            A[i] = temp;
        }
        for(int i=0;i<n;i++)
        {
            System.out.print(A[i]+" ");
        }
    }
}
