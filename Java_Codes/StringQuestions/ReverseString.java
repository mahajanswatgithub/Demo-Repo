package StringQuestions;
import java.util.*;
public class ReverseString {
    public static void main(String[] args) {
        String s = "hello";

 //1....// String rev = "";
        // for(int i=0;i<s.length();i++)
        // {
        //     rev = s.charAt(i)+rev;
        // }
        // System.out.println(rev);

        char ch[] = s.toCharArray();
        int n = ch.length;
        for(int i=0;i<ch.length/2;i++)
        {
            char temp = ch[i];
            ch[i] = ch[n-1-i];
            ch[n-1-i] = temp;
        }
        System.out.println(new String(ch));
    }
}
