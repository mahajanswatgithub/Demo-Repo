import java.util.HashMap;

public class RomanToInteger {
    public static void main(String args[])
    {
        String s = "XIV";
        HashMap<Character, Integer> hm = new HashMap<>();
        hm.put('I', 1);
        hm.put('V', 5);
        hm.put('X', 10);
        hm.put('L', 50);
        hm.put('C', 100);
        hm.put('D', 500);
        hm.put('M', 1000);

        int res=0;
        int prevVal=0;
        for(int i=s.length()-1;i>=0;i--)
        {
            int currVal=hm.get(s.charAt(i));
            if(currVal < prevVal)
            {
                res-=currVal;
            }
            else
            {
                res+=currVal;
            }
            prevVal = currVal;
        }
        System.out.println(res);

    }
    
}
