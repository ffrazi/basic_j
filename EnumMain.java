enum Status
{
    Running, Failed, Pending, Success;
}

public class EnumMain
{
    public static void main(String[] args)
    {
        Status s = Status.Pending;

        // normal usage
        System.out.println(s);

        // ordinal value (index position)
        System.out.println(s.ordinal());

        // loop through all enum values
        Status[] ss = Status.values();

        for (Status st : ss)
        {
            System.out.println(st + " : " + st.ordinal());
        }
    }
}
