class A
{
    public void show1()
    {
        System.out.println("In A show");
    }
}

class B extends A
{
    public void show2()
    {
        System.out.println("In B show");
    }
}

public class upanddowncasting
{
    public static void main(String[] args)
    {
        // UPCASTING (Child → Parent reference)
        A obj = new B();
        obj.show1();   // allowed

        // DOWNCASTING (Parent ref → Child)
        B obj1 = (B) obj;
        obj1.show2();  // allowed after downcasting
    }
}
