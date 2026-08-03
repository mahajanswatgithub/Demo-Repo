package FunctionInterfaces;

import java.time.LocalDate;
import java.util.function.Supplier;

public class SupplierExample {
    public static void main(String[] args) 
    {
        Supplier<LocalDate> getCurrentDate = LocalDate::now;
        System.out.println(getCurrentDate.get()); // Output: current date

    }
}
