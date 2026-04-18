class MethodOverloading
{
    public int add(int n1, int n2, int n3)
    {
        return n1 + n2 + n3;
    }

    public int add(int n1, int n2)
    {
        return n1 + n2;
    }

    public double add(double n1, int n2)
    {
        return n1 + n2;
    }
}

// Child class for Method Overriding
class AdvancedCalculator extends MethodOverloading
{
    @Override
    public int add(int n1, int n2)
    {
        System.out.println("Overridden add method called");
        return n1 + n2 + 10;   // changed behavior
    }
}

public class methodover
{
    public static void main(String[] args)
    {
        MethodOverloading obj1 = new MethodOverloading();

        System.out.println(obj1.add(2, 3));        // Overloading
        System.out.println(obj1.add(2, 3, 4));     // Overloading
        System.out.println(obj1.add(2.5, 3));      // Overloading

        MethodOverloading obj2 = new AdvancedCalculator();
        System.out.println(obj2.add(2, 3));        // Overriding
    }
}



