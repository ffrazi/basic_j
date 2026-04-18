import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Streamdemowithparallel {

    public static void main(String[] args) {

        List<Integer> nums = Arrays.asList(4, 5, 7, 3, 2, 6);

        // ---------- Normal Stream with filter, map, reduce ----------
        Stream<Integer> s1 = nums.stream();
        Stream<Integer> s2 = s1.filter(n -> n % 2 == 0);   // even numbers
        Stream<Integer> s3 = s2.map(n -> n * 2);          // double them

        int result = s3.reduce(0, (c, e) -> c + e);       // sum
        System.out.println("Result using reduce: " + result);

        // ---------- Stream with sorted ----------
        Stream<Integer> sortedValues = nums.stream()
                                            .filter(n -> n % 2 == 0)
                                            .sorted();

        System.out.println("Sorted even numbers:");
        sortedValues.forEach(n -> System.out.println(n));

        // ---------- Parallel Stream ----------
        System.out.println("Parallel Stream output:");
        nums.parallelStream()
            .filter(n -> n % 2 == 0)
            .map(n -> n * 2)
            .forEach(n -> System.out.println(n));
    }
}
