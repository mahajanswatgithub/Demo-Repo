@FunctionalInterface
interface FunctionalInterfaceDemo {

    void absMethod(); 
}
class Test
{
    public static void testImplementation()
    {
        System.out.print("This is Method reference");
    }
}
public class MethodReference {
    public static void main(String[] args) {
        FunctionalInterfaceDemo functionalInterfacedemo = Test :: testImplementation;
        functionalInterfacedemo.absMethod();
        // FunctionalInterfaceDemo f = () -> System.out.print("Method Reference");
        // f.absMethod();
    }
}
