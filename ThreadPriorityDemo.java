class A extends Thread
{
    public void run()
    {
        System.out.println("Thread A Priority : " + this.getPriority());

        for (int i = 1; i <= 5; i++)
        {
            System.out.println("Hi");
            try
            {
                Thread.sleep(500);
            }
            catch (Exception e) {}
        }
    }
}

class B extends Thread
{
    public void run()
    {
        System.out.println("Thread B Priority : " + this.getPriority());

        for (int i = 1; i <= 5; i++)
        {
            System.out.println("Hello");
            try
            {
                Thread.sleep(500);
            }
            catch (Exception e) {}
        }
    }
}

public class ThreadPriorityDemo
{
    public static void main(String[] args)
    {
        A obj1 = new A();
        B obj2 = new B();

        // setting priorities
        obj1.setPriority(Thread.MIN_PRIORITY);   // 1
        obj2.setPriority(Thread.MAX_PRIORITY);   // 10

        // getting priorities
        System.out.println("Obj1 Priority : " + obj1.getPriority());
        System.out.println("Obj2 Priority : " + obj2.getPriority());

        obj1.start();
        obj2.start();
    }
}
