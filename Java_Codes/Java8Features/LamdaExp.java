
interface MathOperation
{
    int Operate(int a,int b);
}
public class LamdaExp {

    static int Operate(int a,int b,MathOperation op)
    {
        return op.Operate(a,b);
    }

    public static void main(String args[])
    {
        MathOperation add = (a,b)->a+b;
        System.out.println(Operate(10,5,add));
    }
    
}
