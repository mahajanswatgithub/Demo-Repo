package FunctionInterfaces;

import java.util.*;
import java.util.function.Consumer;

public class ConsumerExample {
    public static void main(String[] args) 
    {
        // Create a list of strings
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");

        Consumer<String> printUpperCase = (String name) -> System.out.println(name.toUpperCase());
        names.forEach(printUpperCase);
        
        // Consumer<String> printUpperCase = s -> System.out.println(s.toUpperCase());
        // printUpperCase.accept("hello"); 

    }
   

}
