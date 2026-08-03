package StringQuestions;
import java.util.*;
public class AnagramRemoval {

    public static int makeAnagram(String s1,String s2)
    {
        HashMap<Character,Integer> hm = new HashMap<>();
        for(char ch1 : s1.toCharArray())
        {
            hm.put(ch1,hm.getOrDefault(ch1,0)+1);
        }
        for(char ch2 : s2.toCharArray())
        {
            hm.put(ch2,hm.getOrDefault(ch2,0)-1);
        }
        int removals = 0;
        for(int count : hm.values())
        {
            removals+=Math.abs(count);
        }
        return removals;

    }
    public static void main(String[] args) {
        String s1 = "listenss";
        String s2 = "silentfghklkjhg";

        int removals = makeAnagram(s1, s2);

        System.out.println("Number of characters to remove to make them anagrams: " + removals);
    }
}
