import java.util.ArrayList;
import java.util.Collection;

public class collectionarraylistdemo
{
    public static void main(String[] args)
    {
        // Using Collection interface with Generics
        Collection<Integer> nums = new ArrayList<>();

        nums.add(6);
        nums.add(5);
        nums.add(8);
        nums.add(2);
        // nums.add("5");   // not allowed because of generics

        // Iterating using Object reference (Telusko explanation style)
        for (Object n : nums)
        {
            int num = (Integer) n;   // Type casting from Object to Integer
            System.out.println(num * 2);
        }
    }
}
