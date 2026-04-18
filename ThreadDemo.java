class A extends Thread
{
    public void run()
    {
        for (int i = 1; i <= 5; i++)
        {
            System.out.println("Hi");
            try
            {
                Thread.sleep(1000);
            }
            catch (Exception e) {}
        }
    }
}

public class ThreadDemo
{
    public static void main(String[] args)
    {
        A obj = new A();
        obj.start();   // start() creates a new thread
    }
}
