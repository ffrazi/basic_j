class A
{
    public void show()
    {
        System.out.println("in A show");
    }
}

class B extends A
{
    public void show()
    {
        System.out.println("in B show");
    }
}

class C extends A
{
    public void show()
    {
        System.out.println("in C show");
    }
}

public class DynamicMethodDispatch
{
    public static void main(String[] args)
    {
        A obj = new A();
        obj.show();      // reference of parent class

        obj = new B();
        obj.show();   // calls B's show()

        obj = new C();
        obj.show();   // calls C's show()
    }
}
