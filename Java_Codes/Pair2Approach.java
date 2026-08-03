import java.util.*;
public class Pair2Approach {
    public static void main(String[] args) {
        int A[] = {1,2,3,4,5,6};
        int tar = 7;
        int n = A.length;
        HashMap<Integer,Integer> hs = new HashMap<>();
        for(int i=0;i<n;i++)
        {
            int part = tar-A[i];
            if(hs.containsKey(part))
            {
                System.out.println(A[i]+" "+part);
            }
            else{
                hs.put(A[i],part);
            }
        }
    }
}
