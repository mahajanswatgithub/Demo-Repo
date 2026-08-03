package StringQuestions;
import java.util.*;
public class MaxFrequencyOfLetters {
    public static void main(String[] args) {
        String s = "abcdddderfghhhh";
        HashMap<Character,Integer> hm = new HashMap<>();

        for(char ch : s.toCharArray())
        {
            hm.put(ch,hm.getOrDefault(ch,0)+1);
           
        }
        
        int max = 0;
        char maxChar = '0';
        for(char ch : hm.keySet())
        {
            //int currFreq = hm.get(ch);
            if(hm.get(ch) > max)
            {
                max = hm.get(ch);
                maxChar = ch;
            }
        }
        System.out.print(maxChar+" "+max);
    }
    
}
