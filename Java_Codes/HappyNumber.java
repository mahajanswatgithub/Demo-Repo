import java.util.*;
public class HappyNumber {

    public static void main(String args[])
    { 
      HashSet<Integer> hs = new HashSet<>();
      int n = 19;
      while(!hs.contains(n))
      {
            hs.add(n);
            int sum = 0;
            while(n!=0)
            {
                int temp = n%10;
                sum+= temp * temp;
                n = n/10;
            }
            n=sum;
      }
      System.out.println(n==1);
    }
    
}
