public class printELeInArrayWhichIsEqualToGivenSum {

    static void includeElement(int A[], int n, int sum) 
    { 
        for (int i = 0; i < n; i++) 
        { 
    
            if ((sum - A[i]) >= 0)
            { 
                sum = sum - A[i]; 
                System.out.print(A[i] + " "); 
            } 
        } 
    } 
    public static void main(String[] args) 
    {
        int A[] = { 3, 5, 3, 2, 1 }; 
        int n = A.length; 
        int sum = 10; 
    
        includeElement(A, n, sum); 
    }
}
