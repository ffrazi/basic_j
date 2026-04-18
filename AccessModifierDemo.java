class A
{
    public int a = 10;        // accessible everywhere
    protected int b = 20;     // same package + subclasses
    int c = 30;               // default (same package only)
    private int d = 40;       // same class only

    public void show()
    {
        System.out.println(a);   // OK
        System.out.println(b);   // OK
        System.out.println(c);   // OK
        System.out.println(d);   // OK
    }
}

class B extends A
{
    public void display()
    {
        System.out.println(a);   // OK (public)
        System.out.println(b);   // OK (protected)
        System.out.println(c);   // OK (default, same package)
        // System.out.println(d); // private – NOT accessible
    }
}

public class AccessModifierDemo
{
    public static void main(String[] args)
    {
        A obj = new A();
        obj.show();

        B obj2 = new B();
        obj2.display();

        System.out.println(obj.a);   // OK
        // System.out.println(obj.b); // (only subclass or same package)
        // System.out.println(obj.c); // (same package only)
        // System.out.println(obj.d); // private
    }
}
