//import java.util.stream.Collectors;
//import java.util.*;
public class MissingNum
{
	public static void main(String[] args) {
	    
	   int A[] = {1,2,3,4,4};
	   int n = A.length;
	   int sum = 0;
	   
       for(int i=0;i<n-1;i++)
	   {
        if(A[i]==A[i+1])
        {
	      /// System.out.println(A[i]);
           A[i]=0;
        }
	   }
	   for(int i=0;i<n;i++)
	   {
	       sum+=A[i];
	   }
	   int sum1 = n*(n+1)/2;
	   
	   System.out.println(sum1-sum);
	   
	   //System.out.println(" Prime");
// 	    List<Integer> x = Arrays.asList(1,2,3,3,4,5,5,6);
// 	    List<Integer> a = x.stream().distinct().collect(Collectors.toList());
// 		System.out.println(a);
	}
}
