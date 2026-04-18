interface A
{
    // variables (public static final by default)
    int age = 20;
    String name = "Navin";

    // abstract methods (public abstract by default)
    void show();
    void config();
}

interface X
{
    void run();
}

interface Y extends X
{
    // nothing here
}

// concrete class implementing interfaces
class B implements A, Y
{
    public void show()
    {
        System.out.println("Show method from A");
    }

    public void config()
    {
        System.out.println("Config method from A");
    }
    public void run()
    {
        System.out.println("Run method from X");
    }
}

public class interfacedemo
{
    public static void main(String[] args)
    {
        // object using A reference
        A obj1 = new B();
        obj1.show();
        obj1.config();
        System.out.println(A.age);
        System.out.println(A.name);

        // object using X reference
        X obj2 = new B();
        obj2.run();
        // X has no methods, only reference holding object
    }
}
