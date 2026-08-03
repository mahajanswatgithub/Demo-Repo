import java.util.*;
public class Main
{
   public static void main(String[] args) {
      
        int[] A = {3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5};

        Arrays.sort(A);

        // int currentElement = array[0];
        // int count = 1;

        // for (int i = 1; i < array.length; i++) {
        //     if (array[i] == currentElement) {
        //         count++;
        //     } else {
        //         System.out.println("Element: " + currentElement + ", Occurrence: " + count);
        //         currentElement = array[i];
        //         count = 1;
        //     }
        // }

        // HashMap<Integer,Integer> hm = new HashMap<>();
        // for(int ele : A)
        // {
        //     hm.put(ele,hm.getOrDefault(ele,0)+1);
        // }
        // int maxEle = A[0];
        // int maxCount=0;
        // for(int ele : hm.keySet())
        // {
        //     if(hm.get(ele) > maxCount)
        //     {
        //         maxCount = hm.get(ele);
        //         maxEle = ele;
        //     }
        // }
        // System.out.println(maxEle+" ");
        
        int currEle = A[0];
        int count = 0;

        for(int ele : A)
        {
            if(ele==currEle)
            {
                count++;
            }
            else{
                System.out.println(currEle+" "+count);
                currEle = ele;
                count=1;
            }
        }

    }


}
