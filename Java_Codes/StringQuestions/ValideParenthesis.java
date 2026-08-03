package StringQuestions;
import java.util.*;

public class ValideParenthesis {
    public static void main(String[] args) 
    {
        String s = "(}";
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            if(ch=='(' || ch=='[' || ch=='{')
            {
                st.push(ch);
            }
            else if(st.size()!=0 && st.peek() == '(' && ch == ')')
            {
                st.pop();
            }
            else if(st.size()!=0 && st.peek() == '[' && ch == ']')
            {
                st.pop();
            }
            else if(st.size()!=0 && st.peek() == '{' && ch == '}')
            {
                st.pop();
            }
            else
            {
                System.out.println("false");
                return;
            }
        }
        System.out.println(st.size()==0);
        
    }
}
