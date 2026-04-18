final class Calc        // final class
{
    final double PI = 3.14;   // final variable

    public final int add(int a, int b)   // final method
    {
        return a + b;
    }

    public void show()
    {
        System.out.println("PI value: " + PI);
    }
}

/*
//  This will cause an error because Calc is final
class AdvCalc extends Calc
{
    public int add(int a, int b)   // cannot override final method
    {
        return a + b + 10;
    }
}
*/

public class FinalKeywordDemo
{
    public static void main(String[] args)
    {
        Calc obj = new Calc();

        System.out.println("Sum: " + obj.add(5, 5));
        obj.show();

        // obj.PI = 3.1415;   //cannot change final variable
    }
}
