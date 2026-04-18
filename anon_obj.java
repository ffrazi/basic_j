class A
{
    public A()
    {
        System.out.println("in A");
    }

    public A(int n)
    {
        System.out.println("in A int");
    }
}

class B extends A
{
    public B()
    {
        super();
        System.out.println("in B");
    }

    public B(int n)
    {
        this();
        System.out.println("in B int");
    }
}

public class anon_obj
{
    public static void main(String[] args)
    {
        new B();
        new B();
        new B();
           // anonymous object
    }
}