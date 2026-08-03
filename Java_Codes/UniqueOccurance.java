import java.util.*;
public class UniqueOccurance {
    public static void main(String args[])
    {
        int A[] = {1,2,2,1,1,3};
        
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int ele : A)
        {
            hm.put(ele,hm.getOrDefault(ele, 0)+1);
        }

        HashMap<Integer,Integer> ans = new HashMap<>();
        for(int ele : hm.keySet())
        {
            ans.put(hm.get(ele),1);
        }
        System.out.println(hm.size()==ans.size());
    
        
    }


}
