// Interface
interface Computer
{
    // interface methods are public & abstract by default
    void code();
}

// Laptop class implements Computer
class Laptop implements Computer
{
    public void code()
    {
        System.out.println("Code, compile, run (Laptop)");
    }
}

// Desktop class implements Computer
class Desktop implements Computer
{
    public void code()
    {
        System.out.println("Code, compile, run faster (Desktop)");
    }
}

// Developer class
class Developer
{
    public void devApp(Computer comp)
    {
        comp.code();   // dynamic method dispatch
    }
}

// Main class
public class needInterface
{
    public static void main(String[] args)
    {
        Computer lap = new Laptop();
        Computer desk = new Desktop();

        Developer navin = new Developer();

        navin.devApp(lap);
        navin.devApp(desk);
    }
}
