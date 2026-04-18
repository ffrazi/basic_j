import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Num implements Comparable<Num>
{
    int value;

    public Num(int value)
    {
        this.value = value;
    }

    @Override
    public int compareTo(Num other)
    {
        // Compare based on unit digit
        return (this.value % 10) - (other.value % 10);
    }

    @Override
    public String toString()
    {
        return value + "";
    }
}

public class UnitDigitComparable
{
    public static void main(String[] args)
    {
        List<Num> nums = new ArrayList<>();

        nums.add(new Num(43));
        nums.add(new Num(31));
        nums.add(new Num(72));
        nums.add(new Num(29));

        Collections.sort(nums);   // uses compareTo()

        System.out.println(nums);
    }
}
