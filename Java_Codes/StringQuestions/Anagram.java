package StringQuestions;
public class Anagram {
    public static void main(String[] args) {
        String s = "abcdr";
        String r = "bcdde";

        int freq[] = new int[26];
        if(s.length()!=r.length())
        {
            System.out.println("false");
            return;
        }
        for(int i=0;i<s.length();i++)
        {
            freq[s.charAt(i)-'a']++;
            freq[r.charAt(i)-'a']--;
        }
        // int remove=0;
        // for(int c : freq)
        // {
        //     remove+=Math.abs(c);
        // }

        // System.out.println(remove);
        for(int i=0;i<26;i++)
        {
            if(freq[i] > 0)
            {
                System.out.println("false");
                return;
            }
        }
        System.out.println("true");
    }
}
