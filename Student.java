import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student implements Comparable<Student> {

    int age;
    String name;

    // Constructor
    public Student(int age, String name) {
        this.age = age;
        this.name = name;
    }

    // Comparable method (natural sorting by age)
    @Override
    public int compareTo(Student that) {
        if (this.age > that.age)
            return 1;
        else if (this.age < that.age)
            return -1;
        else
            return 0;
    }

    // For readable output
    @Override
    public String toString() {
        return "Student [age=" + age + ", name=" + name + "]";
    }

    // Main method
    public static void main(String[] args) {

        List<Student> studs = new ArrayList<>();

        studs.add(new Student(21, "Navin"));
        studs.add(new Student(12, "John"));
        studs.add(new Student(18, "Parul"));
        studs.add(new Student(20, "Kiran"));

        // Uses compareTo() automatically
        Collections.sort(studs);

        for (Student s : studs) {
            System.out.println(s);
        }
    }
}
