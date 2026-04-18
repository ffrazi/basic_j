public class trycatchdemo
{
    public static void main(String[] args)
    {
        int i = 0;
        int j = 0;

        try
        {
            j = 18 / i;              // ArithmeticException
            System.out.println("Inside try block");
        }
        catch (ArithmeticException e)
        {
            System.out.println("Cannot divide by zero");
        }
        catch (Exception e)
        {
            System.out.println("Something went wrong");
        }
        finally
        {
            System.out.println("Finally block always executes");
        }

        System.out.println("Program continues...");
    }
}
