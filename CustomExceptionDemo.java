// Custom Exception class
class MyException extends Exception
{
    public MyException(String message)
    {
        super(message);
    }
}

public class CustomExceptionDemo
{
    public static void main(String[] args)
    {
        int i = 20;
        int j = 0;

        try
        {
            if (j == 0)
            {
                throw new MyException("This is my own exception");
            }

            int result = i / j;
            System.out.println(result);
        }
        catch (MyException e)
        {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Bye");
    }
}
