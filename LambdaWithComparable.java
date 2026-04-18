import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class LambdaWithComparable {

    public static void main(String[] args) {

        List<Student> studs = new ArrayList<>();

        studs.add(new Student(21, "Navin"));
        studs.add(new Student(12, "John"));
        studs.add(new Student(18, "Parul"));
        studs.add(new Student(20, "Kiran"));

        // Lambda expression for sorting by age
        Comparator<Student> com = (i, j) -> i.age > j.age ?1:-1;

        Collections.sort(studs, com);

        for (Student s : studs) {
            System.out.println(s);
        }
    }
}

// Normal Student class (NO Comparable here)
class Student {

    int age;
    String name;

    public Student(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public String toString() {
        return "Student [age=" + age + ", name=" + name + "]";
    }
}
