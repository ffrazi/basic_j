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

class SciFiCalc extends AdvCalc
{
    public double power(int a, int b)
    {
        return Math.pow(a, b);
    }

    public int mod(int a, int b)
    {
        return a % b;
    }
}

public class MultilevelInheritance
{
    public static void main(String[] args)
    {
        SciFiCalc obj = new SciFiCalc();

        System.out.println("Sum: " + obj.sum(10, 5));
        System.out.println("Diff: " + obj.diff(10, 5));
        System.out.println("Mul: " + obj.mul(10, 5));
        System.out.println("Div: " + obj.div(10, 5));
        System.out.println("Power: " + obj.power(2, 3));
        System.out.println("Mod: " + obj.mod(10, 3));
    }
}
