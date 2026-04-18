import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class integercomparable {
    public static void main(String[] args) {

        List<Integer> nums = new ArrayList<>();
        nums.add(43);
        nums.add(31);
        nums.add(72);
        nums.add(29);

        // Uses Comparable<Integer> internally
        Collections.sort(nums);

        System.out.println(nums);
    }
}
