import java.util.HashMap;

public class MaxWordInPara {
    public static void main(String args[])
    {
        String s = "This is a paragraph. This paragraph contains words. Words have different frequencies. This is an example.";

        if (s == null || s.isEmpty()) {
            System.out.println("String is Empty");
            return;
        }
        String w[] = s.split(" ");
        HashMap<String,Integer> hm = new HashMap<>();

        for(String ele : w)
        {
            hm.put(ele,hm.getOrDefault(ele,0)+1);
        }

        String maxWord = null;
        int maxCountWord = 0;
        for(String ele : hm.keySet())
        {
            if(hm.get(ele) > maxCountWord)
            {
                maxCountWord = hm.get(ele);
                maxWord = ele;
            }
        }
        System.out.print(maxWord+" "+maxCountWord);
    }
}
