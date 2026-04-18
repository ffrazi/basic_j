import java.util.ArrayList;
import java.util.List;

public class listarraylist
{
    public static void main(String[] args)
    {
        List<Integer> nums = new ArrayList<Integer>();

        nums.add(6);
        nums.add(5);
        nums.add(8);
        nums.add(2);
        // nums.add("5");  //  not allowed (Generics)

        // get(index)
        System.out.println(nums.get(2));  // prints element at index 2

        // Traditional loop (commented as in screenshot)
        /*
        for (Object n : nums)
        {
            int num = (Integer) n;
            System.out.println(num * 2);
        }
        */
    }
}
