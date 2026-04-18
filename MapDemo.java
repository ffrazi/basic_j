import java.util.HashMap;
import java.util.Map;

public class MapDemo
{
    public static void main(String[] args)
    {
        Map<String, Integer> students = new HashMap<>();

        // put(key, value)
        students.put("Navin", 56);
        students.put("Harsh", 23);
        students.put("Suman", 67);
        students.put("Kiran", 92);

        // duplicate key → value gets replaced
        students.put("Harsh", 88);

        System.out.println(students);

        // get value using key
        System.out.println(students.get("Navin"));

        // iterate using entrySet()
        for (Map.Entry<String, Integer> entry : students.entrySet())
        {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
