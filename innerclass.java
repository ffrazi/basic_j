class A
{
    int age = 20;

    public void show()
    {
        System.out.println("In A show");
    }

    // NON-STATIC INNER CLASS
    class B
    {
        public void config()
        {
            System.out.println("In B config (non-static inner class)");
        }
    }

    // STATIC INNER CLASS
    static class C
    {
        public void display()
        {
            System.out.println("In C display (static inner class)");
        }
    }
}

public class innerclass
{
    public static void main(String[] args)
    {
        // outer class object
        A obj = new A();
        obj.show();

        // NON-STATIC INNER CLASS object (needs outer object)
        A.B obj1 = obj.new B();
        obj1.config();

        // STATIC INNER CLASS object (NO outer object needed)
        A.C obj2 = new A.C();
        obj2.display();
    }
}
