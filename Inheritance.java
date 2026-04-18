class Calc
{
    public int sum(int a, int b)
    {
        return a + b;
    }

    public int diff(int a, int b)
    {
        return a - b;
    }
}

class AdvCalc extends Calc
{
    public int mul(int a, int b)
    {
        return a * b;
    }

    public int div(int a, int b)
    {
        return a / b;   // assume b != 0
    }
}

public class Inheritance
{
    public static void main(String[] args)
    {
        AdvCalc obj = new AdvCalc();

        System.out.println("Sum: " + obj.sum(10, 5));
        System.out.println("Diff: " + obj.diff(10, 5));
        System.out.println("Mul: " + obj.mul(10, 5));
        System.out.println("Div: " + obj.div(10, 5));
    }
}
