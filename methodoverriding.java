//Method overriding occurs when a child class provides a specific implementation of a method already defined in its parent class.
class Calc
{
    public int add(int a, int b)
    {
        return a + b;
    }
}

class AdvCalc extends Calc
{
    // Method overriding
    public int add(int a, int b)
    {
        return a + b + 10;   // modified behavior
    }
}

public class methodoverriding
{
    public static void main(String[] args)
    {
        Calc obj = new AdvCalc();   // upcasting (runtime polymorphism)

        System.out.println(obj.add(5, 5));
    }
}
