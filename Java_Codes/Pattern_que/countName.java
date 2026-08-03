package Pattern_que;

import java.util.HashMap;

public class countName {
    public static void main(String args[])
    {
        String s = "Myname";

        HashMap<String,Integer> hm = new HashMap<>();

        for(char ch : s.toCharArray())
        {
            hm.put(ch,hm.getOrDefault(ch,0)+1);
            System.out.println(ch+" ");
        }
    }
    
}
