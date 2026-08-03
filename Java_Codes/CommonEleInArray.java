import java.util.*;
public class CommonEleInArray {
    public static void main(String args[])
    {
        int A[] = {1,2,3,4};
        int B[] = {1,2};

        HashSet<Integer> hs = new HashSet<>();
        for(int i=0;i<A.length;i++)
        {
            for(int j=0;j<B.length;j++)
            {
                if(A[i]==A[j])
                {
                    hs.add(A[i]);
                }
            }
        }
        System.out.println(hs);
    }
    
}
