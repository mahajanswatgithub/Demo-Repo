package FunctionInterfaces;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class PredicateExample {
    public static void main(String[] args) 
    {

         List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Example 1: Test if a number is even using Predicate
        System.out.println("Example 1: Test if a number is even using Predicate:");
        Predicate<Integer> isEvenPredicate = (Integer num) -> num % 2 == 0;
        numbers.forEach(num -> {
            if (isEvenPredicate.test(num)) 
            {
                System.out.println(num + " is even");
            } 
            else 
            {
                System.out.println(num + " is odd");
            }
        });
        // Predicate<Integer> isEven = n -> n % 2 == 0;
        // System.out.println(isEven.test(5)); // Output: false
    }
}
