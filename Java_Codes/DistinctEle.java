import java.util.*;
public class DistinctEle {
        public static void main(String[] args) {
            int A[] = {1,2,9,3,4,6,5,7};
           // int n = A.length;
            HashSet<Integer> hs = new HashSet<>();

            int ele = 1;
            for(int a : A)
            {
                hs.add(a);
            }
            for(int i=0;i<hs.size();i++)
            {
                if(!hs.contains(ele))
                {
                    System.out.println(ele);
                    return;
                }
                else
                {
                    ele++;
                }
            }
          
            
        }
}
