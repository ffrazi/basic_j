public class throwdemo
{
    public static void main(String[] args)
    {
        int i = 20;
        int j = 0;

        try
        {
            if (j == 0)
            {
                throw new ArithmeticException("Cannot divide by zero");
            }

            int result = i / j;
            System.out.println(result);
        }
        catch (ArithmeticException e)
        {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Bye");
    }
}
