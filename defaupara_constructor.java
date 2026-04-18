class Human {

    private int age;
    private String name;

    // Default constructor
    public Human() {
        age = 0;
        name = "Unknown";
    }

    // Parameterized constructor
    public Human(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }
}

public class defaupara_constructor {
    public static void main(String[] args) {

        Human h1 = new Human();
        System.out.println(h1.getName() + " : " + h1.getAge());

        Human h2 = new Human(11, "Navin");
        System.out.println(h2.getName() + " : " + h2.getAge());
    }
}
