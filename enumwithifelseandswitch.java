enum Status
{
    Running, Failed, Pending, Success;
}

public class enumwithifelseandswitch
{
    public static void main(String[] args)
    {
        Status s = Status.Running;

        System.out.println(s);

        // -------- IF - ELSE --------
        if (s == Status.Running)
        {
            System.out.println("All good");
        }
        else if (s == Status.Failed)
        {
            System.out.println("Try again");
        }
        else if (s == Status.Pending)
        {
            System.out.println("Please wait");
        }
        else
        {
            System.out.println("Done");
        }

        // -------- SWITCH --------
        switch (s)
        {
            case Running:
                System.out.println("All good");
                break;

            case Failed:
                System.out.println("Try again");
                break;

            case Pending:
                System.out.println("Please wait");
                break;

            default:
                System.out.println("Done");
        }
    }
}
