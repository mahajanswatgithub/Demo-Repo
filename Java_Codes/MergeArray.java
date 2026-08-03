public class MergeArray 
{
    public static void main(String args[])
    {
        int A[] = {1,2,3,5};
        int n1 = A.length;
        int B[] = {4,5,6,7,8};
        int n2 = B.length;
        int C[] =new int[n1+n2];
        int i=0;
        int j=0;
        int k=0;
        while(i<n1 && j<n2)
        {
            if(A[i] < B[j])
            {
                C[k++] = A[i++];
            }
            else{
                C[k++] = B[j++];
            }
        }
        while(i<n1)
        {
            C[k++] = A[i++];
        }
        while(j<n2)
        {
            C[k++] = B[j++];
        }
        for(i=0;i<C.length;i++)
            System.out.print(C[i]+" ");

    }    
}
