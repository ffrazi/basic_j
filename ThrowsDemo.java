class A
{
    public void show() throws ClassNotFoundException
    {
        Class.forName("XUY");   // checked exception
    }
}

public class ThrowsDemo
{
    public static void main(String[] args)
    {
        A obj = new A();

        try
        {
            obj.show();
        }
        catch (ClassNotFoundException e)
        {
            System.out.println("Class not found");
        }

        System.out.println("Bye");
    }
}
