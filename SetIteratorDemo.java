import java.util.HashSet;
import java.util.TreeSet;
import java.util.Iterator;
import java.util.Set;

public class SetIteratorDemo
{
    public static void main(String[] args)
    {
        // ---------------- HASHSET ----------------
        // No order, no duplicates
        Set<Integer> hs = new HashSet<>();

        hs.add(6);
        hs.add(3);
        hs.add(8);
        hs.add(3);   // duplicate -> ignored
        hs.add(1);

        System.out.println("HashSet output:");
        System.out.println(hs);

        // Iterator with HashSet
        System.out.println("Iterating HashSet:");
        Iterator<Integer> it1 = hs.iterator();
        while (it1.hasNext())
        {
            System.out.println(it1.next());
        }

        // ---------------- TREESET ----------------
        // Sorted order, no duplicates
        Set<Integer> ts = new TreeSet<>();

        ts.add(6);
        ts.add(3);
        ts.add(8);
        ts.add(3);   // duplicate -> ignored
        ts.add(1);

        System.out.println("\nTreeSet output:");
        System.out.println(ts);

        // Iterator with TreeSet
        System.out.println("Iterating TreeSet:");
        Iterator<Integer> it2 = ts.iterator();
        while (it2.hasNext())
        {
            System.out.println(it2.next());
        }
    }
}
